package com.foodorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.entity.FoodItem;

public interface FoodItemRepository
        extends JpaRepository<FoodItem, Long> {

    List<FoodItem> findByCategory(String category);

    List<FoodItem> findByFoodNameContainingIgnoreCase(String foodName);

    List<FoodItem> findByPriceLessThanEqual(Double price);

    List<FoodItem> findByAvailableTrue();
}
