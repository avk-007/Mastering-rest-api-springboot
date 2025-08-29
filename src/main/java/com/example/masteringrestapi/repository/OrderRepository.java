package com.example.masteringrestapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.masteringrestapi.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
