package com.example.order_service.dto;

import com.example.order_service.model.CustomerOrder;

import java.util.List;

public record CustomerOrdersResponse(
        CustomerResponse customer,
        List<CustomerOrder> orders
) {
}