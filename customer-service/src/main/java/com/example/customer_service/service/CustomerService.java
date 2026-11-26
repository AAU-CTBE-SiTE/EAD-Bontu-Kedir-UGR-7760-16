package com.example.customer_service.service;

import com.example.customer_service.model.Customer;
import com.example.customer_service.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Optional<Customer> getCustomerById(String id) {
        return repository.findById(id);
    }

    public Customer updateCustomer(String id, Customer updated) {

        Customer customer = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        customer.setName(updated.getName());
        customer.setEmail(updated.getEmail());

        return repository.save(customer);
    }

    public void deleteCustomer(String id) {
        repository.deleteById(id);
    }
}
