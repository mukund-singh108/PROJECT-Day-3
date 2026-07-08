package com.example.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.order.entity.Order;
import com.example.order.reposatory.OrderRepo;

@Service
public class OrderService {
//	@Autowired
//	private OrderRepo repo;
//	public Order saveOrder(Order order)
//	{
//		return repo.save(order);
//	}
	@Autowired
	RestTemplate restTemplate;
	public String placeOrder(String product)
	{
		String paymentStatus=restTemplate.getForObject("http://localhost:8082/payments/"+product, String.class);
		if(paymentStatus.equals("Payment Success"))
		{
			return "order placed";
		}
		return "Stock not there... ";
	}
}
