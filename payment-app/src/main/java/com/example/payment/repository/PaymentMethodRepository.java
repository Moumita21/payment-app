package com.example.payment.repository;

import com.example.payment.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<PaymentMethod, Long> means:
//   - entity type = PaymentMethod
//   - primary key type = Long
//
// Spring automatically gives us: save(), findAll(), findById(),
// deleteById() — no SQL needed!
public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {

    // Custom finder — Spring reads the method name and writes the SQL
    // SELECT * FROM payment_methods WHERE name = ?
    Optional<PaymentMethod> findByName(String name);

    boolean existsByName(String name);
}
