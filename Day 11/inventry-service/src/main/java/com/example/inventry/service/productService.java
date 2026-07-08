package com.example.inventry.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventry.entity.Product;
import com.example.inventry.reposatory.inventryRepo;

@Service
public class productService {
	@Autowired
	private inventryRepo repo;
	public String checkStock(String productName)
	{
		Optional<Product> p=repo.findByProductName(productName);
		if(p.isPresent()&&p.get().getQuantity()>0)
		{
			return "Available";
		}
		return "Not in stock";
	}
}
