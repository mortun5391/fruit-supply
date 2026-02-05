package com.example.fruits.service;

import com.example.fruits.dto.ReportResponse;
import com.example.fruits.dto.ReportRowDto;
import com.example.fruits.entity.Delivery;
import com.example.fruits.entity.DeliveryItem;
import com.example.fruits.model.ProductType;
import com.example.fruits.repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportService {

    private final DeliveryRepository deliveryRepository;

    public ReportService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    @Transactional(readOnly = true)
    public ReportResponse report(LocalDate from, LocalDate to) {
        List<Delivery> deliveries = deliveryRepository.findByDeliveryDateBetween(from, to);

        Map<ReportKey, List<DeliveryItem>> grouped = deliveries.stream()
                .flatMap(d -> d.getItems().stream())
                .collect(Collectors.groupingBy(item -> new ReportKey(
                        item.getDelivery().getSupplier().getId(),
                        item.getDelivery().getSupplier().getName(),
                        item.getProductType())));

        List<ReportRowDto> rows = new ArrayList<>();
        for (Map.Entry<ReportKey, List<DeliveryItem>> entry : grouped.entrySet()) {
            BigDecimal totalWeight = entry.getValue().stream()
                    .map(DeliveryItem::getWeightKg)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal totalCost = entry.getValue().stream()
                    .map(DeliveryItem::getTotalCost)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            ReportKey key = entry.getKey();
            rows.add(new ReportRowDto(key.supplierId, key.supplierName, key.productType,
                    key.productType.getDisplayName(), totalWeight, totalCost));
        }

        rows.sort(Comparator.comparing(ReportRowDto::supplierName).thenComparing(ReportRowDto::productType));

        BigDecimal grandWeight = rows.stream().map(ReportRowDto::totalWeightKg).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal grandCost = rows.stream().map(ReportRowDto::totalCost).reduce(BigDecimal.ZERO, BigDecimal::add);

        return new ReportResponse(from, to, rows, grandWeight, grandCost);
    }

    private record ReportKey(Long supplierId, String supplierName, ProductType productType) {}
}
