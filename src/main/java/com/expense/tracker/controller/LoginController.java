package com.expense.tracker.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.tracker.JWT.JwtUtil;
import com.expense.tracker.entity.User;
import com.expense.tracker.service.UserService;

@RestController
@RequestMapping("/expense_tracker")
public class LoginController {
	Logger logger = LoggerFactory.getLogger(LoginController.class);
	
	@Autowired
	private UserService userService;
	

	@PostMapping("/login")
	public String login(@RequestBody User user) {
		logger.info("Attempting to authenticate user: {}", user.getUserName());
		return userService.verifyUserCredentials(user);
	}

}


