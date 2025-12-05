package com.telusko.SpringSec1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.SpringSec1.model.User;
import com.telusko.SpringSec1.service.UserService;

@RestController
public class UserController 
{
	@Autowired
	private UserService service;
	
	BCryptPasswordEncoder bcrypt=new BCryptPasswordEncoder(12);
	
	@PostMapping("/adduser")
	public User register(@RequestBody User user)
	{
		System.out.println(user);
//		String password=user.getPassword();
//		user.setPassword(bcrypt.encode(password));
		
		user.setPassword(bcrypt.encode(user.getPassword()));
		return service.registerUser(user);
	}

}
