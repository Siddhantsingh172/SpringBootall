package com.cg.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.dto.Userdto;
import com.cg.services.UserService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class MyController {
	@Autowired
	UserService us;
	
	@PostMapping("/register")
	public String registerUser(@RequestBody Userdto dto) {
		return us.registerUser(dto);
	}
	@GetMapping("/user/profile")
	public String userProfile() {
		return "welcome to profile page";
		
	}
	@GetMapping("/admin/dashboard")
	public String adminDashboard() {
		return "welcome to dashboard";
		
	}

}
