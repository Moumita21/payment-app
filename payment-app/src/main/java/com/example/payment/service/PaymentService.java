package com.example.payment.service;

import com.example.payment.model.PaymentMethod;
import com.example.payment.model.Transaction;
import com.example.payment.repository.PaymentMethodRepository;
import com.example.payment.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service marks this as the "brain" of the app.
// It sits between the controller (HTTP) and the repository (database).
@Service
public class PaymentService {

    // Spring injects these automatically (dependency injection)
    private final PaymentMethodRepository paymentRepo;
    private final TransactionRepository   txRepo;

    public PaymentService(PaymentMethodRepository paymentRepo,
                          TransactionRepository txRepo) {
        this.paymentRepo = paymentRepo;
        this.txRepo      = txRepo;
    }

    // ── ADD a payment method ───────────────────────────────
    public PaymentMethod addPaymentMethod(PaymentMethod pm) {
        if (paymentRepo.existsByName(pm.getName())) {
            throw new IllegalArgumentException(
                "A payment method named '" + pm.getName() + "' already exists.");
        }
        return paymentRepo.save(pm); // INSERT into MySQL
    }

    // ── GET all payment methods ────────────────────────────
    public List<PaymentMethod> getAllMethods() {
        return paymentRepo.findAll(); // SELECT * FROM payment_methods
    }

    // ── DELETE a payment method ────────────────────────────
    public void deleteMethod(String name) {
        PaymentMethod pm = paymentRepo.findByName(name)
            .orElseThrow(() -> new IllegalArgumentException("Not found: " + name));
        paymentRepo.delete(pm);
    }

    // ── MAKE a payment — this is your original pm.pay() logic ──
    public Transaction makePayment(String name) {
        PaymentMethod pm = paymentRepo.findByName(name)
            .orElseThrow(() -> new IllegalArgumentException("Not found: " + name));

        // This mirrors your original PaymentMethod interface's pay() method.
        // In a real app you'd call a payment gateway here.
        System.out.println("Processing payment via " + pm.getType()
                           + " (" + pm.getDetail() + ")");

        // Save the transaction record
        Transaction tx = new Transaction(pm.getName(), pm.getType(), "SUCCESS");
        return txRepo.save(tx);
    }

    // ── GET all transactions ───────────────────────────────
    public List<Transaction> getAllTransactions() {
        return txRepo.findAll();
    }
}
