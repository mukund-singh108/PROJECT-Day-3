package com.example.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment.entity.Payment;
import com.example.payment.service.paymentService;

@RestController
@RequestMapping("/payments")
public class paymentController {
//	@Autowired
//	private paymentService service;
//	
//	@PostMapping
//	public Payment savePayment(@RequestBody Payment payment)
//	{
//		return service.savePayment(payment);
//	}
//	@GetMapping
//	public List<Payment> getAllPayment()
//	{
//		return service.getAllPayment();
//	}
//	@GetMapping("/{id}")
//	public Payment getPaymentById(@PathVariable Long id)
//	{
//		return service.getPaymentById(id);
//	}
	
	@Autowired
	public paymentService service;
	@GetMapping("/{product}")
	public String pay(@PathVariable String product)
	{
		return service.processPayment(product);
	}
}
