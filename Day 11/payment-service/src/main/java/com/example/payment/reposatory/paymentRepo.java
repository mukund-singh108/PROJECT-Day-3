package com.example.payment.reposatory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.payment.entity.Payment;

public interface paymentRepo extends JpaRepository<Payment, Long> {

}
