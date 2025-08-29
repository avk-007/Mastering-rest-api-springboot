package com.example.masteringrestapi.service;

import com.example.masteringrestapi.dto.OrderRequestDTO;
import com.example.masteringrestapi.dto.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO placeOrder(OrderRequestDTO request);
}
