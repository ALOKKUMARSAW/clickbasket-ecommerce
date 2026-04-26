package com.clickbasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clickbasket.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
