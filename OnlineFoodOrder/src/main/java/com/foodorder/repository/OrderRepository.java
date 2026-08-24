package com.foodorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.entity.Order;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByCustomerName(String customerName);

    List<Order> findByFoodItem(String foodItem);

    List<Order> findByFoodItemContainingIgnoreCase(String foodItem);

    List<Order> findByPriceLessThanEqual(Double price);
}
