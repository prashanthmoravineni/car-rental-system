package com.example.CarRentalSystem41.repository;


import com.example.CarRentalSystem41.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
}