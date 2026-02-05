package com.example.fruits.dto;

import java.time.LocalDate;
import java.util.List;

public record DeliveryDto(Long id, Long supplierId, String supplierName, LocalDate deliveryDate, List<DeliveryItemDto> items) {
}
