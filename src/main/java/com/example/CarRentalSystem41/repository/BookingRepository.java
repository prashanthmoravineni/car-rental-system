package com.example.CarRentalSystem41.repository;



import com.example.CarRentalSystem41.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}