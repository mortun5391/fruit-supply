package com.example.fruits.service;

import com.example.fruits.dto.DeliveryDto;
import com.example.fruits.dto.DeliveryItemDto;
import com.example.fruits.dto.DeliveryItemRequest;
import com.example.fruits.dto.DeliveryRequest;
import com.example.fruits.entity.Delivery;
import com.example.fruits.entity.DeliveryItem;
import com.example.fruits.entity.Supplier;
import com.example.fruits.entity.SupplierPrice;
import com.example.fruits.model.ProductType;
import com.example.fruits.repository.DeliveryRepository;
import com.example.fruits.repository.SupplierPriceRepository;
import com.example.fruits.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class DeliveryService {

    private final SupplierRepository supplierRepository;
    private final SupplierPriceRepository priceRepository;
    private final DeliveryRepository deliveryRepository;

    public DeliveryService(SupplierRepository supplierRepository,
                           SupplierPriceRepository priceRepository,
                           DeliveryRepository deliveryRepository) {
        this.supplierRepository = supplierRepository;
        this.priceRepository = priceRepository;
        this.deliveryRepository = deliveryRepository;
    }

    @Transactional
    public DeliveryDto registerDelivery(DeliveryRequest request) {
        Supplier supplier = supplierRepository.findById(request.supplierId())
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + request.supplierId()));

        LocalDate date = request.deliveryDate();
        Delivery delivery = new Delivery(supplier, date);

        for (DeliveryItemRequest itemRequest : request.items()) {
            DeliveryItem item = toDeliveryItem(itemRequest, supplier.getId(), date);
            delivery.addItem(item);
        }

        Delivery saved = deliveryRepository.save(delivery);
        return mapToDto(saved);
    }

    @Transactional(readOnly = true)
    public List<DeliveryDto> listDeliveries() {
        return deliveryRepository.findAll().stream().map(this::mapToDto).toList();
    }

    private DeliveryItem toDeliveryItem(DeliveryItemRequest req, Long supplierId, LocalDate date) {
        ProductType productType = req.productType();
        SupplierPrice price = priceRepository.findActivePrice(supplierId, productType, date)
                .orElseThrow(() -> new IllegalArgumentException("No active price for product " + productType + " on " + date));
        BigDecimal pricePerKg = price.getPricePerKg();
        return new DeliveryItem(productType, req.weightKg(), pricePerKg);
    }

    private DeliveryDto mapToDto(Delivery delivery) {
        List<DeliveryItemDto> items = delivery.getItems().stream()
                .map(i -> new DeliveryItemDto(i.getId(), i.getProductType(), i.getWeightKg(), i.getPricePerKg(), i.getTotalCost()))
                .toList();
        return new DeliveryDto(delivery.getId(), delivery.getSupplier().getId(), delivery.getSupplier().getName(), delivery.getDeliveryDate(), items);
    }
}
