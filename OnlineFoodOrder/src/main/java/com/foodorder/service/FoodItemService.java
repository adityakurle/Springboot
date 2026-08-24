package com.foodorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.foodorder.entity.FoodItem;
import com.foodorder.repository.FoodItemRepository;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public FoodItem addFood(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public List<FoodItem> getAllFood() {
        return foodItemRepository.findAll();
    }

    public FoodItem getFoodById(Long id) {

        return foodItemRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Food item not found"));
    }

    public FoodItem updateFood(Long id, FoodItem foodItem) {

        FoodItem existingFood = getFoodById(id);

        existingFood.setFoodName(foodItem.getFoodName());
        existingFood.setCategory(foodItem.getCategory());
        existingFood.setPrice(foodItem.getPrice());
        existingFood.setAvailable(foodItem.isAvailable());

        return foodItemRepository.save(existingFood);
    }

    public void deleteFood(Long id) {

        FoodItem existingFood = getFoodById(id);

        foodItemRepository.delete(existingFood);
    }

    public List<FoodItem> searchByName(String name) {

        return foodItemRepository
                .findByFoodNameContainingIgnoreCase(name);
    }

    public List<FoodItem> searchByCategory(String category) {

        return foodItemRepository
                .findByCategory(category);
    }

    public List<FoodItem> findByPrice(Double price) {

        return foodItemRepository
                .findByPriceLessThanEqual(price);
    }

    public List<FoodItem> getAvailableFood() {

        return foodItemRepository
                .findByAvailableTrue();
    }
}
