package com.expense.tracker.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.expense.tracker.JWT.JwtUtil;
import com.expense.tracker.entity.User;
import com.expense.tracker.repository.UserRepository;



@Service
public class UserService {
	Logger logger = LoggerFactory.getLogger(UserService.class);
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private AuthenticationManager authenticationManager;

	public void addUser(User user) {
		User existingUser = userRepository.findByUserName(user.getUserName());
		if (existingUser != null) {
            logger.warn("User already exists with username: {}", user.getUserName());
            throw new RuntimeException("User already exists");
        }
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		User savedUser = userRepository.save(user);
		if (savedUser == null) {
            logger.error("Error adding user: {}", user);
            throw new RuntimeException("User not added");
        }
		logger.info("User added successfully: {}", savedUser);

	}


public User getUserById(Long id) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    logger.info("Retrieved user: {}", user);

    // Decode the password (if applicable)
    String decodedPassword = passwordEncoder.matches(user.getPassword(), user.getPassword()) ? user.getPassword() : "Unable to decode";
    user.setPassword(decodedPassword);

    return user;
}

public List<User> getAllUsers() {
    List<User> users = userRepository.findAll();
    if (users.isEmpty()) {
        logger.warn("No users found");
        return null;
    }

    // Decode passwords for all users
    users.forEach(user -> {
        String decodedPassword = passwordEncoder.matches(user.getPassword(), user.getPassword()) ? user.getPassword() : "Unable to decode";
        user.setPassword(decodedPassword);
    });

    logger.info("Retrieved {} users", users.size());
    return users;
}

	
	public String verifyUserCredentials(User userDetails) {
		Authentication authentication = 
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        userDetails.getUserName(), 
                        userDetails.getPassword()));
		
		if (authentication.isAuthenticated()) {
            return jwtUtil.generateToken(userDetails.getUserName());
            		
        } else {
            return "Authentication failed!";
        }
	}
	

}
