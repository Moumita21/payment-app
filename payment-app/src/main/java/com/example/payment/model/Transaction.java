package com.example.payment.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Every time someone clicks "Pay", we save a Transaction row
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentMethodName; // which method was used
    private String paymentMethodType; // CREDIT_CARD / UPI etc.
    private String status;            // SUCCESS or FAILED
    private LocalDateTime paidAt;     // when it happened

    // ── Constructors ─────────────────────────────────────
    public Transaction() {}

    public Transaction(String name, String type, String status) {
        this.paymentMethodName = name;
        this.paymentMethodType = type;
        this.status            = status;
        this.paidAt            = LocalDateTime.now();
    }

    // ── Getters ───────────────────────────────────────────
    public Long getId()                   { return id; }
    public String getPaymentMethodName()  { return paymentMethodName; }
    public String getPaymentMethodType()  { return paymentMethodType; }
    public String getStatus()             { return status; }
    public LocalDateTime getPaidAt()      { return paidAt; }
}
