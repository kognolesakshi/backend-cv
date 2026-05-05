package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Payment;
import com.example.ProjectBackend.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment) {
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("Paid");
        payment.setTransactionReference("TXN" + System.currentTimeMillis());

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}

