package com.example.fruits.dto;

import com.example.fruits.model.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DeliveryItemRequest(
        @NotNull ProductType productType,
        @NotNull @DecimalMin("0.01") BigDecimal weightKg
) {
}
