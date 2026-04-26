package com.clickbasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clickbasket.entity.PaymentTransaction;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, Long> {
}
