package com.example.masteringrestapi.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.masteringrestapi.dto.OrderRequestDTO;
import com.example.masteringrestapi.dto.OrderResponseDTO;
import com.example.masteringrestapi.entity.Inventory;
import com.example.masteringrestapi.entity.Order;
import com.example.masteringrestapi.repository.InventoryRepository;
import com.example.masteringrestapi.repository.OrderRepository;
import com.example.masteringrestapi.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    private final InventoryRepository inventoryRepo;
    private final OrderRepository orderRepo;

    public OrderServiceImpl(InventoryRepository inventoryRepo, OrderRepository orderRepo) {
        this.inventoryRepo = inventoryRepo;
        this.orderRepo = orderRepo;
    }

    @Override
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO request) {
        Inventory inv = inventoryRepo.findByProductName(request.getProductName())
                .orElseThrow(() -> new IllegalArgumentException("Product not found in inventory"));
        if (inv.getAvailableQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Insufficient inventory");
        }
        inv.setAvailableQuantity(inv.getAvailableQuantity() - request.getQuantity());
        inventoryRepo.save(inv);

        Order order = new Order();
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order = orderRepo.save(order);

        OrderResponseDTO resp = new OrderResponseDTO();
        resp.setId(order.getId());
        resp.setProductName(order.getProductName());
        resp.setQuantity(order.getQuantity());
        resp.setStatus("PLACED");
        return resp;
    }
}
