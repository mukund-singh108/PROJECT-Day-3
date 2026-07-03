package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Login;
import com.example.demo.services.MyService;
import com.example.demo.services.MyServices;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;



@Controller
@Validated
public class LoginController {
	@Autowired
	private MyService service;
	@GetMapping("/login")
	public String showLoginPage()
	{
		return service.showLoginPage();
	}
	@PostMapping("/login")
	public String handelLogin( @RequestParam String username,@RequestParam String password,Model model)
	{
		return service.handelLogin(username, password, model);
	}
	// Add this inside your LoginController class

	@GetMapping("/register")
	public String showRegisterPage(Model model) {
	    model.addAttribute("login", new Login()); 
	    return "register"; 
	}

	@PostMapping("/register")
	public String handleRegister(@Valid Login login, BindingResult result, Model model) {
	    if (result.hasErrors()) {
	        return "register"; 
	    }
	    
	    service.add(login); 
	    model.addAttribute("success", "Registration successful! Please log in.");
	    return "redirect:/login"; 
	}
}
