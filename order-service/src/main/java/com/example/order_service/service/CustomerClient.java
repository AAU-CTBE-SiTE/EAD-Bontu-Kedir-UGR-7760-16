
package com.example.order_service.service;

import com.example.order_service.dto.CustomerResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public com.example.order_service.dto.CustomerResponse getCustomerById(String id) {

        return restClient.get()
                .uri("/customers/{id}", id)
                .retrieve()
                .body(CustomerResponse.class);
    }
}
