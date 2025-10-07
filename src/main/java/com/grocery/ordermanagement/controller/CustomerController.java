package com.grocery.ordermanagement.controller;

import com.grocery.ordermanagement.entity.Customer;
import com.grocery.ordermanagement.service.CustomerService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public Customer create(@RequestBody Customer c) { return service.create(c); }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer c) { return service.update(id, c); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
