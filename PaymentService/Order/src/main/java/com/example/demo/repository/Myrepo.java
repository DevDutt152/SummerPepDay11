package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Order;

public interface Myrepo extends JpaRepository<Order, Long> {

}
