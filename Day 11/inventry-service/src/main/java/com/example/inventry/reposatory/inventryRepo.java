package com.example.inventry.reposatory;


import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventry.entity.Product;

public interface inventryRepo extends JpaRepository<Product, Long> {
	Optional<Product> findByProductName(String productName);
}
