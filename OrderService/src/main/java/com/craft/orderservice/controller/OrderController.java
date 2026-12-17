package com.craft.orderservice.controller;

import com.craft.orderservice.model.Orders;
import com.craft.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping("/allorders")
    public List<Orders> getAllOrders() { return orderService.getAllOrders(); }

    @GetMapping("/customer/{customerId}")
    public List<Orders> getByCustomer(@PathVariable String customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orders> getById(@PathVariable String id) {
        return ResponseEntity.of(orderService.getOrderById(id));
    }

    @PostMapping
    public Orders create(@RequestBody Orders order) {
        order.setId(null);
        return orderService.saveOrder(order);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Orders> update(@PathVariable String id, @RequestBody Orders order) {
        if (orderService.getOrderById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        order.setId(id);
        return ResponseEntity.ok(orderService.saveOrder(order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
