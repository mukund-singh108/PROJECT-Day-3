package com.example.inventry.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventry.entity.Product;
import com.example.inventry.reposatory.inventryRepo;

@Service
public class inventryService {
	@Autowired
	private inventryRepo repo;
	
	public Product saveProduct(Product product)
	{
		return repo.save(product);
	}
	
	public List<Product> getAllProduct()
	{
		return repo.findAll();
	}
	
	public Product getProductById(Long id)
	{
		return repo.findById(id).orElse(null);
	}
	public Product updateProduct(Long id,Product product)
	{
		Product e=repo.findById(id).orElse(null);
		if(e!=null)
		{
			e.setProductName(product.getProductName());
			e.setQuantity(product.getQuantity());
			return repo.save(e);
		}
		return null;
	}
	
	 public void deleteProduct(Long id) {
	        repo.deleteById(id);
	    }
}
