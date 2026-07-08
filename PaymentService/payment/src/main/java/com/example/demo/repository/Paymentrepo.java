package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Payment;

public interface Paymentrepo extends JpaRepository<Payment, Long> {

}
