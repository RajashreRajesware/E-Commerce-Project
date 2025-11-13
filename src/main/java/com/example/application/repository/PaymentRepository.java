package com.example.application.repository;

import com.example.application.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    List<Payment> findByUserEmail(String email);

    Payment findByRazorpayOrderId(String razorpayOrderId);

}
