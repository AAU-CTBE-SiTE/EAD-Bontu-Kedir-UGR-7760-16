package com.example.order_service.controller;

import com.example.order_service.dto.CreateOrderRequest;
import com.example.order_service.dto.CustomerOrdersResponse;
import com.example.order_service.model.CustomerOrder;
import com.example.order_service.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public CustomerOrder createOrder(
            @RequestBody CreateOrderRequest request) {
        return service.createOrder(request);
    }

    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public CustomerOrder getOrderById(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    public CustomerOrdersResponse getOrdersByCustomerId(
            @PathVariable String customerId) {
        return service.getOrdersByCustomerId(customerId);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
    }
}