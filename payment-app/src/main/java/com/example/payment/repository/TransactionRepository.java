package com.example.payment.repository;

import com.example.payment.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get all transactions for one payment method
    List<Transaction> findByPaymentMethodNameOrderByPaidAtDesc(String name);
}
