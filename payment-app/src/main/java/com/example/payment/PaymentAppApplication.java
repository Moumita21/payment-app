package com.example.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This is the starting point of the whole application.
// @SpringBootApplication sets up everything automatically.
@SpringBootApplication
public class PaymentAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(PaymentAppApplication.class, args);
    }
}
