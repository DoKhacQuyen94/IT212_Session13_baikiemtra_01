package org.example.kiemtra.repository;
import org.example.kiemtra.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<Booking, Long> {}
