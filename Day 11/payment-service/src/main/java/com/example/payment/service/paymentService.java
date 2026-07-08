package com.example.payment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.payment.entity.Payment;
import com.example.payment.reposatory.paymentRepo;

@Service
public class paymentService {
//	@Autowired
//	private paymentRepo repo;
//	
//	public Payment savePayment(Payment payment)
//	{
//		return repo.save(payment);
//	}
//	
//	public List<Payment> getAllPayment()
//	{
//		return repo.findAll();
//	}
//	
//	public Payment getPaymentById(Long id)
//	{
//		return repo.findById(id).orElse(null);
//	}
	
	@Autowired
	RestTemplate restTemplate;
	public String processPayment(String product)
	{
		String stockStatus=restTemplate.getForObject("http://localhost:8083/inventry/check/"+product, String.class);
		if(stockStatus.equals("Available"))
		{
			return "Payment Success";
		}
		return "Failur: get gud or it may be out of stock";
	}
}
