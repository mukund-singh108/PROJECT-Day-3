package com.example.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.order.entity.Order;
import com.example.order.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
//	@Autowired
//	private OrderService service;
//	
//	@PostMapping
//	public Order saveOrder(@RequestBody Order order)
//	{
//		return service.saveOrder(order);
//	}
	@Autowired
	OrderService service;
	@GetMapping("/{product}")
	public String order(@PathVariable String product)
	{
		return service.placeOrder(product);
	}
}
