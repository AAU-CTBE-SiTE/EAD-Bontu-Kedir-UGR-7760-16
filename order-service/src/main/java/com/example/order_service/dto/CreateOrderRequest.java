
package com.example.order_service.dto;

public record CreateOrderRequest(
        String customerId,
        String products
) {
}
