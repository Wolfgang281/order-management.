package com.grocery.ordermanagement.service;

import com.grocery.ordermanagement.entity.GroceryItem;
import com.grocery.ordermanagement.repository.GroceryItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GroceryItemService {
    private final GroceryItemRepository repo;

    public GroceryItemService(GroceryItemRepository repo) {
        this.repo = repo;
    }

    public List<GroceryItem> getAll() {
        return repo.findAll();
    }

    public GroceryItem getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
    }

    public GroceryItem create(GroceryItem item) {
        return repo.save(item);
    }

    public GroceryItem update(Long id, GroceryItem item) {
        GroceryItem existing = getById(id);
        existing.setName(item.getName());
        existing.setCategory(item.getCategory());
        existing.setPrice(item.getPrice());
        existing.setQuantity(item.getQuantity());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
