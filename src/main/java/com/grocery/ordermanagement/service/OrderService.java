package com.grocery.ordermanagement.service;

import com.grocery.ordermanagement.entity.*;
import com.grocery.ordermanagement.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final GroceryItemRepository itemRepo;

    public OrderService(OrderRepository orderRepo, CustomerRepository customerRepo, GroceryItemRepository itemRepo) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
        this.itemRepo = itemRepo;
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order create(Order order) {
        order.setOrderDate(LocalDate.now());
        double total = order.getGroceryItems().stream().mapToDouble(GroceryItem::getPrice).sum();
        order.setTotalPrice(total);
        return orderRepo.save(order);
    }

    public Order update(Long id, Order order) {
        Order existing = getById(id);
        existing.setGroceryItems(order.getGroceryItems());
        existing.setCustomer(order.getCustomer());
        existing.setTotalPrice(order.getTotalPrice());
        return orderRepo.save(existing);
    }

    public void delete(Long id) {
        orderRepo.deleteById(id);
    }
}
