package com.example.payment.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

// @Entity tells JPA: "this class is a database table"
// Each field below becomes a column in MySQL
@Entity
@Table(name = "payment_methods")
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment ID
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(unique = true) // no two methods with the same name
    private String name;

    // Type can be: CREDIT_CARD, DEBIT_CARD, or UPI
    @NotBlank(message = "Type is required")
    private String type;

    // Extra detail: card number for cards, upiId for UPI
    private String detail;

    // ── Constructors ─────────────────────────────────────
    public PaymentMethod() {}

    public PaymentMethod(String name, String type, String detail) {
        this.name   = name;
        this.type   = type;
        this.detail = detail;
    }

    // ── Getters & Setters ─────────────────────────────────
    public Long getId()               { return id; }
    public String getName()           { return name; }
    public void setName(String name)  { this.name = name; }
    public String getType()           { return type; }
    public void setType(String type)  { this.type = type; }
    public String getDetail()         { return detail; }
    public void setDetail(String d)   { this.detail = d; }
}
