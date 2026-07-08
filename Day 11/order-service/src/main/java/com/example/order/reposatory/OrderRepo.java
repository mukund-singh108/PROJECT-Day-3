package com.example.order.reposatory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {

}
