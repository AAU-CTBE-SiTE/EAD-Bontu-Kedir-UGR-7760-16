package org.aau.lab12.order;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    public OrderController(OrderRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<Order> all() {
        return repository.findAll();
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> byCustomer(@PathVariable String customerId) {
        return repository.findByCustomerId(customerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestBody Order order) {
        if (order.getCustomerId() == null || !order.getCustomerId().matches("\\d+")
                || order.getProductName() == null || order.getProductName().isBlank()
                || order.getQuantity() == null || order.getQuantity() < 1
                || order.getPrice() == null || order.getPrice() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid order");
        }
        try {
            // service-to-service call: ask customer-service whether the customer exists
            restTemplate.getForObject("http://customer-service/api/customers/{id}",
                    String.class, order.getCustomerId());
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown customer");
        }
        order.setId(null);
        return repository.save(order);
    }
}
