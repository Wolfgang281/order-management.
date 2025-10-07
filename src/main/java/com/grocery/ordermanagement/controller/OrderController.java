package com.grocery.ordermanagement.controller;

import com.grocery.ordermanagement.entity.Order;
import com.grocery.ordermanagement.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public Order create(@RequestBody Order order) { return service.create(order); }

    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @RequestBody Order order) { return service.update(id, order); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
