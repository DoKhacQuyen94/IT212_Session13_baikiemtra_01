package org.example.kiemtra.service;

import org.example.kiemtra.model.*;
import org.example.kiemtra.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    public Payment processRefund(Booking booking) {
        Payment refund = Payment.builder()
                .booking(booking)
                .amount(booking.getTotalPrice())
                .paymentType(PaymentType.REFUND)
                .status(PaymentStatus.SUCCESS)
                .transactionDate(LocalDateTime.now())
                .build();
        return paymentRepository.save(refund);
    }

    public Payment processPenalty(Booking booking) {
        BigDecimal penaltyAmount = booking.getTotalPrice().multiply(BigDecimal.valueOf(0.5)); // 50% penalty
        Payment penalty = Payment.builder()
                .booking(booking)
                .amount(penaltyAmount)
                .paymentType(PaymentType.PENALTY)
                .status(PaymentStatus.SUCCESS)
                .transactionDate(LocalDateTime.now())
                .build();
        return paymentRepository.save(penalty);
    }
}
