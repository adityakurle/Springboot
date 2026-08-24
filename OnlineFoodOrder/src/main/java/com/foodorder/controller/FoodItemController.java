package com.foodorder.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.entity.FoodItem;
import com.foodorder.service.FoodItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/menu")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @PostMapping
    public ResponseEntity<FoodItem> addFood(
            @Valid @RequestBody FoodItem foodItem) {

        return ResponseEntity.ok(
                foodItemService.addFood(foodItem));
    }

    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFood() {

        return ResponseEntity.ok(
                foodItemService.getAllFood());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getFoodById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                foodItemService.getFoodById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> updateFood(
            @PathVariable Long id,
            @Valid @RequestBody FoodItem foodItem) {

        return ResponseEntity.ok(
                foodItemService.updateFood(id, foodItem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFood(
            @PathVariable Long id) {

        foodItemService.deleteFood(id);

        return ResponseEntity.ok(
                "Food item deleted successfully");
    }

    @GetMapping("/search")
    public ResponseEntity<List<FoodItem>> searchByName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                foodItemService.searchByName(name));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<FoodItem>> searchByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                foodItemService.searchByCategory(category));
    }

    @GetMapping("/price/{price}")
    public ResponseEntity<List<FoodItem>> findByPrice(
            @PathVariable Double price) {

        return ResponseEntity.ok(
                foodItemService.findByPrice(price));
    }

    @GetMapping("/available")
    public ResponseEntity<List<FoodItem>> getAvailableFood() {

        return ResponseEntity.ok(
                foodItemService.getAvailableFood());
    }
}
