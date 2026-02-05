package com.example.fruits.service;

import com.example.fruits.dto.CreateSupplierRequest;
import com.example.fruits.dto.SupplierDto;
import com.example.fruits.dto.SupplierPriceRequest;
import com.example.fruits.entity.Supplier;
import com.example.fruits.entity.SupplierPrice;
import com.example.fruits.repository.SupplierPriceRepository;
import com.example.fruits.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierPriceRepository priceRepository;

    public SupplierService(SupplierRepository supplierRepository, SupplierPriceRepository priceRepository) {
        this.supplierRepository = supplierRepository;
        this.priceRepository = priceRepository;
    }

    public List<SupplierDto> listSuppliers() {
        return supplierRepository.findAll().stream()
                .map(s -> new SupplierDto(s.getId(), s.getName()))
                .toList();
    }

    @Transactional
    public SupplierDto create(CreateSupplierRequest request) {
        Supplier supplier = new Supplier(request.name());
        Supplier saved = supplierRepository.save(supplier);
        return new SupplierDto(saved.getId(), saved.getName());
    }

    @Transactional
    public SupplierPrice addPrice(Long supplierId, SupplierPriceRequest request) {
        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + supplierId));

        if (request.endDate().isBefore(request.startDate())) {
            throw new IllegalArgumentException("End date must be after start date");
        }

        SupplierPrice price = new SupplierPrice(
                supplier,
                request.productType(),
                request.pricePerKg(),
                request.startDate(),
                request.endDate()
        );
        return priceRepository.save(price);
    }

    public List<SupplierPrice> findPrices(Long supplierId) {
        return priceRepository.findBySupplierId(supplierId);
    }
}
