package com.example.payment.controller;

import com.example.payment.model.PaymentMethod;
import com.example.payment.model.Transaction;
import com.example.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController = this class handles HTTP requests and returns JSON
// @RequestMapping = all endpoints here start with /api
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // allows the HTML frontend to call this
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // GET /api/payments  →  returns all payment methods as JSON
    @GetMapping("/payments")
    public List<PaymentMethod> getAll() {
        return service.getAllMethods();
    }

    // POST /api/payments  →  add a new payment method
    // Body example: { "name": "myCard", "type": "CREDIT_CARD", "detail": "4111..." }
    @PostMapping("/payments")
    public ResponseEntity<?> add(@Valid @RequestBody PaymentMethod pm) {
        try {
            PaymentMethod saved = service.addPaymentMethod(pm);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/payments/{name}  →  remove a payment method
    @DeleteMapping("/payments/{name}")
    public ResponseEntity<?> delete(@PathVariable String name) {
        try {
            service.deleteMethod(name);
            return ResponseEntity.ok("Deleted: " + name);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST /api/payments/{name}/pay  →  trigger a payment
    @PostMapping("/payments/{name}/pay")
    public ResponseEntity<?> pay(@PathVariable String name) {
        try {
            Transaction tx = service.makePayment(name);
            return ResponseEntity.ok(tx);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET /api/transactions  →  payment history
    @GetMapping("/transactions")
    public List<Transaction> transactions() {
        return service.getAllTransactions();
    }
}
