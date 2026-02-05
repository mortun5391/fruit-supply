package com.example.fruits.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ReportResponse(LocalDate from,
                             LocalDate to,
                             List<ReportRowDto> rows,
                             BigDecimal totalWeightKg,
                             BigDecimal totalCost) {
}
