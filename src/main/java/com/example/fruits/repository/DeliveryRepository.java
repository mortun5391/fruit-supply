package com.example.fruits.repository;

import com.example.fruits.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByDeliveryDateBetween(LocalDate from, LocalDate to);
}
