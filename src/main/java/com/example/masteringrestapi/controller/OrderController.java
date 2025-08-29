package com.example.masteringrestapi.controller;

import com.example.masteringrestapi.dto.OrderRequestDTO;
import com.example.masteringrestapi.dto.OrderResponseDTO;
import com.example.masteringrestapi.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Orders", description = "Transactional order placement with inventory check")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @Operation(summary = "Place order")
    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(@Valid @RequestBody OrderRequestDTO req) {
        return ResponseEntity.status(201).body(orderService.placeOrder(req));
    }
}
