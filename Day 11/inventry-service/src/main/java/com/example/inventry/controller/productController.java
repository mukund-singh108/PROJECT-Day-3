package com.example.inventry.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventry.service.productService;

@RestController
@RequestMapping("/inventry")
public class productController {
	@Autowired
	public productService service;
	
	@GetMapping("/check/{name}")
	public String checkStock(@PathVariable String name)
	{
		return service.checkStock(name);
	}
}
