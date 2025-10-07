package com.grocery.ordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.grocery.ordermanagement.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
