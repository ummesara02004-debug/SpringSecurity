package com.Springsecurity.controller;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController

public class home {
	
	@RequestMapping("/home")
	public String login() {
		return "Spring Security";
	}
}
