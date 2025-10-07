package com.grocery.ordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.grocery.ordermanagement.entity.GroceryItem;

public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {}
