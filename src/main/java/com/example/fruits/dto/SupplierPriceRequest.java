package com.example.fruits.dto;

import com.example.fruits.model.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SupplierPriceRequest(
        @NotNull ProductType productType,
        @NotNull @DecimalMin("0.01") BigDecimal pricePerKg,
        @NotNull @FutureOrPresent LocalDate startDate,
        @NotNull LocalDate endDate
) {
}
