package com.example.demo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Login;
import com.example.demo.reposatory.LoginRepo;

@Service
public class MyService {
	@Autowired
	private LoginRepo repo;
	
	public String add(Login l)
	{
		repo.save(l);
		return "Success";
	}
	public String handelLogin( @RequestParam String username,@RequestParam String password,Model model)
	{
		Optional<Login> user = repo.findById(username);

	    if(user.isEmpty())
	    {
	        model.addAttribute("error", "User not found");
	        return "login";
	    }
//		
		Login e=repo.getReferenceById(username);
		if(e.getPassword().equals(password))
		{
			model.addAttribute("username",e.getUsername());
			return "Main";
		}
		model.addAttribute("error","Wrong Password");
		return "login";
	}
	public String showLoginPage() {
		return "login"; // login.html
		
	}
}
