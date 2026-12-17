package com.craft.orderservice.service;

import com.craft.orderservice.model.Orders;
import com.craft.orderservice.repo.OrderRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) { this.orderRepo = orderRepo; }

    public List<Orders> getAllOrders() { return orderRepo.findAll(); }
    public List<Orders> getOrdersByCustomerId(String customerId) { return orderRepo.findByCustomerId(customerId); }
    public Orders saveOrder(Orders order) { return orderRepo.save(order); }
    public void deleteOrder(String id) { orderRepo.deleteById(id); }
    public Optional<Orders> getOrderById(String id) { return orderRepo.findById(id); }
}
