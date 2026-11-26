
package com.example.order_service.service;

import com.example.order_service.dto.CustomerResponse;
import com.example.order_service.dto.CreateOrderRequest;
import com.example.order_service.dto.CustomerOrdersResponse;

import com.example.order_service.model.CustomerOrder;
import com.example.order_service.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;

    public OrderService(
            OrderRepository orderRepository,
            CustomerClient customerClient) {

        this.orderRepository = orderRepository;
        this.customerClient = customerClient;
    }

    // CREATE ORDER
    public CustomerOrder createOrder(CreateOrderRequest request) {

        // Get customer from Customer Service
        CustomerResponse customer =
                customerClient.getCustomerById(request.customerId());

        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        // Save order in MySQL
        CustomerOrder order = new CustomerOrder(
                customer.id(),
                request.products()
        );

        return orderRepository.save(order);
    }

    // GET ALL ORDERS
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    // GET ORDER BY ID
    public CustomerOrder getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    // GET ORDERS BY CUSTOMER ID
    public CustomerOrdersResponse getOrdersByCustomerId(
            String customerId) {

        // Get customer information from MongoDB through API
        CustomerResponse customer =
                customerClient.getCustomerById(customerId);

        // Get orders from MySQL
        List<CustomerOrder> orders =
                orderRepository.findByCustomerId(customerId);

        // Combine both results
        return new CustomerOrdersResponse(customer, orders);
    }

    // DELETE ORDER
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
