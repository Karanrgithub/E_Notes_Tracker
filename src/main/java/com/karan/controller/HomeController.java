package com.karan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.karan.entity.User;
import com.karan.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	@GetMapping("/signin")
	public String login() {
		return "login";
	}
	
	
	
	
	
	//Register User
	
	@PostMapping("/saveuser")
	public String saveUser(@ModelAttribute User user, HttpSession session) {
		
		boolean isCheck=userService.existByEmail(user.getEmail());
		if(isCheck) {
			session.setAttribute("msg", "Email Already Exist");
		}else {
			User newUser =userService.saveUser(user);
			if(newUser!=null) {
				session.setAttribute("msg", "Register Successfully");
			}
			else {
				session.setAttribute("msg", "Something wrong on Server");
			}
			
		}
		
		
		return "redirect:/register";
	}
	
}
