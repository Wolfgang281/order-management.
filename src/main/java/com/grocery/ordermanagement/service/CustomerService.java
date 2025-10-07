package com.grocery.ordermanagement.service;

import com.grocery.ordermanagement.entity.Customer;
import com.grocery.ordermanagement.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }

    public Customer getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer create(Customer c) {
        return repo.save(c);
    }

    public Customer update(Long id, Customer c) {
        Customer existing = getById(id);
        existing.setName(c.getName());
        existing.setEmail(c.getEmail());
        existing.setAddress(c.getAddress());
        existing.setPhone(c.getPhone());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
