package org.example.kiemtra.service;

import org.example.kiemtra.dto.BookingRequest;
import org.example.kiemtra.model.*;
import org.example.kiemtra.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PaymentService paymentService;

    @Transactional
    public Booking createBooking(BookingRequest request) {
        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Booking booking = Booking.builder()
                .customer(customer)
                .checkInDate(request.getCheckInDate())
                .checkOutDate(request.getCheckOutDate())
                .status(BookingStatus.PENDING)
                .totalPrice(BigDecimal.valueOf(1000)) // mock price calculation
                .build();
        
        return bookingRepository.save(booking);
    }

    @Transactional
    public String cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        LocalDateTime now = LocalDateTime.now();
        booking.setCanceledAt(now);
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        long hoursUntilCheckIn = ChronoUnit.HOURS.between(now, booking.getCheckInDate());
        if (hoursUntilCheckIn >= 24) {
            paymentService.processRefund(booking);
            return "Booking cancelled successfully. Full refund initiated.";
        } else {
            paymentService.processPenalty(booking);
            return "Booking cancelled. Penalty fee applied (cancelled within 24h).";
        }
    }
}
