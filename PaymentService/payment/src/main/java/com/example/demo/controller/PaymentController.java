package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Payment;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	@Autowired
	PaymentService service;
	
	@PostMapping
	public Payment save(@RequestBody Payment payment) {
		return service.save(payment);
	}
	
	@GetMapping
	public List<Payment> getAllPayment(){
		return service.getAllPayment();
	}
	
	@GetMapping("/{id}")
	public Payment getPayment(@PathVariable Long id) {
		return service.getPaymentById(id);
	}
}
