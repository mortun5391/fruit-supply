package com.example.fruits.dto;

import com.example.fruits.model.ProductType;

import java.math.BigDecimal;

public record DeliveryItemDto(Long id, ProductType productType, BigDecimal weightKg, BigDecimal pricePerKg, BigDecimal totalCost) {
}
