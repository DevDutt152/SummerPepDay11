package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repository.Myrepo;

@Service
public class OrderService {
	
	@Autowired
	Myrepo repo;
	
	public Order saveOrder(Order order) {
		return repo.save(order);
	}
}
