package com.expense.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.tracker.entity.User;
import com.expense.tracker.service.UserService;

@RestController
@RequestMapping("/expense_tracker")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/user")
	public String addUser(@RequestBody User user) {
		userService.addUser(user);
		return "User added successfully";

	}

	@GetMapping("/user/{id}")
	public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
	
	@GetMapping("/users")
	public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
        

}
