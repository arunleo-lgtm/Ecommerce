package com.commerce.commerce.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerce.commerce.model.EcommercePojo;
import com.commerce.commerce.service.EcommerceService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	EcommerceService ecommerceService;
	
	@PostMapping("/register")
public EcommercePojo UserRegister(@RequestBody EcommercePojo EcommerceDto) {
	ecommerceService.register(EcommerceDto);
	return EcommerceDto;
}
	@GetMapping("/login")
	public String login(@RequestBody EcommercePojo credentials) {
		EcommercePojo existingcred = ecommerceService.login(credentials.getPhoneNumber(),credentials.getPassword());
		return (existingcred !=null) ? "Login Sucessful": "Invalid Credentials";
		
	}
	
}