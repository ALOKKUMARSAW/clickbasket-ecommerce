package com.clickbasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clickbasket.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
