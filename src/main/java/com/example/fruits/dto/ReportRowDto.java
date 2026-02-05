package com.example.fruits.dto;

import com.example.fruits.model.ProductType;

import java.math.BigDecimal;

public record ReportRowDto(Long supplierId,
                           String supplierName,
                           ProductType productType,
                           String productName,
                           BigDecimal totalWeightKg,
                           BigDecimal totalCost) {
}
