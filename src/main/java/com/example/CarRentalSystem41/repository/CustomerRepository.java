package com.example.CarRentalSystem41.repository;



import com.example.CarRentalSystem41.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}