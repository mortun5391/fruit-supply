package com.example.fruits.controller;

import com.example.fruits.dto.CreateSupplierRequest;
import com.example.fruits.dto.SupplierDto;
import com.example.fruits.dto.SupplierPriceRequest;
import com.example.fruits.entity.SupplierPrice;
import com.example.fruits.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<SupplierDto> all() {
        return supplierService.listSuppliers();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierDto create(@Valid @RequestBody CreateSupplierRequest request) {
        return supplierService.create(request);
    }

    @PostMapping("/{supplierId}/prices")
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierPrice addPrice(@PathVariable Long supplierId, @Valid @RequestBody SupplierPriceRequest request) {
        return supplierService.addPrice(supplierId, request);
    }

    @GetMapping("/{supplierId}/prices")
    public List<SupplierPrice> prices(@PathVariable Long supplierId) {
        return supplierService.findPrices(supplierId);
    }
}
