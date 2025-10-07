package com.grocery.ordermanagement.controller;

import com.grocery.ordermanagement.entity.GroceryItem;
import com.grocery.ordermanagement.service.GroceryItemService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class GroceryItemController {

    private final GroceryItemService service;

    public GroceryItemController(GroceryItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<GroceryItem> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public GroceryItem getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) { return service.create(item); }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
