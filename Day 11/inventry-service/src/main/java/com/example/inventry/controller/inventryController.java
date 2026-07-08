package com.example.inventry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventry.entity.Product;
import com.example.inventry.service.inventryService;

@RestController
@RequestMapping("/product")
public class inventryController {
	@Autowired
	private inventryService service;
	
	@PostMapping
	public Product saveProduct(@RequestBody Product product)
	{
		return service.saveProduct(product);
	}
	
	@GetMapping
	public List<Product> getAllProduct()
	{
		return service.getAllProduct();
	}
	
	@GetMapping("/{id}")
	public Product  getProductById(@PathVariable Long id)
	{
		return service.getProductById(id);
	}
	
	@PutMapping("/{id}")
	public Product upgateProduct(@PathVariable Long id, @RequestBody Product product)
	{
		return service.updateProduct(id, product);
	}

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product Deleted Successfully";
    }
}
