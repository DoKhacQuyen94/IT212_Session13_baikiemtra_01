package org.example.kiemtra.service;

import org.example.kiemtra.model.*;
import org.example.kiemtra.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCancelBookingBefore24Hours() {
        Booking booking = new Booking();
        booking.setId(1L);
        booking.setCheckInDate(LocalDateTime.now().plusDays(2)); // More than 24h
        
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        
        String result = bookingService.cancelBooking(1L);
        
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
        assertEquals("Booking cancelled successfully. Full refund initiated.", result);
        verify(paymentService, times(1)).processRefund(booking);
        verify(paymentService, never()).processPenalty(any());
    }

    @Test
    void testCancelBookingWithin24Hours() {
        Booking booking = new Booking();
        booking.setId(2L);
        booking.setCheckInDate(LocalDateTime.now().plusHours(12)); // Less than 24h
        
        when(bookingRepository.findById(2L)).thenReturn(Optional.of(booking));
        
        String result = bookingService.cancelBooking(2L);
        
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
        assertEquals("Booking cancelled. Penalty fee applied (cancelled within 24h).", result);
        verify(paymentService, times(1)).processPenalty(booking);
        verify(paymentService, never()).processRefund(any());
    }
}
