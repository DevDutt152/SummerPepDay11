package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Payment;
import com.example.demo.repository.Paymentrepo;

@Service
public class PaymentService {
	
	@Autowired
	private Paymentrepo repo;
	
	public Payment save(Payment payment) {
		return repo.save(payment);
	}
	
	public List<Payment> getAllPayment(){
		return repo.findAll();
	}
	
	public Payment getPaymentById(Long id) {
		return repo.findById(id).orElse(null);
	}
}
