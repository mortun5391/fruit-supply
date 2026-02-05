package com.example.fruits.controller;

import com.example.fruits.dto.DeliveryDto;
import com.example.fruits.dto.DeliveryRequest;
import com.example.fruits.service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DeliveryDto create(@Valid @RequestBody DeliveryRequest request) {
        return deliveryService.registerDelivery(request);
    }

    @GetMapping
    public List<DeliveryDto> list() {
        return deliveryService.listDeliveries();
    }
}
