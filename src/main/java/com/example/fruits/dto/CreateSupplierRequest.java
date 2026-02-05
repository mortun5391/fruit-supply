package com.example.fruits.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateSupplierRequest(@NotBlank String name) {
}
