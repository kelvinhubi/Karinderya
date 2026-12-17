package com.karinderya.KarinderyaApi.controller;

import com.karinderya.KarinderyaApi.model.dto.requests.DeliveryDetailRequest;
import com.karinderya.KarinderyaApi.model.dto.requests.UpdateOrderStatusRequest;
import com.karinderya.KarinderyaApi.model.dto.response.DeliveryDetailResponse;
import com.karinderya.KarinderyaApi.service.DeliveryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private DeliveryService service;
    private final Map<String, DeliveryService> services;

    public MenuController(DeliveryService service, Map<String, DeliveryService> services) {
        this.service = service;
        this.services = services;
    }

    @PostMapping
    public ResponseEntity<DeliveryDetailRequest> addOrder(@RequestBody DeliveryDetailRequest request,
            @RequestParam String param) {
        service = services.get(param);
        if (service == null) {
            throw new RuntimeException("Error adding order");
        }
        service.addOrder(request);
        return new ResponseEntity<>(request, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrderStatus(
            @RequestBody UpdateOrderStatusRequest request,
            @PathVariable Long id) {
        service.updateOrderStatus(request, id);
        return new ResponseEntity<>("Update Requested!!", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<DeliveryDetailResponse>> getMenu() {
        return new ResponseEntity<>(service.getOrders(), HttpStatus.OK);
    }
}
