package com.foodorder.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.entity.Order;
import com.foodorder.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(
            @Valid @RequestBody Order order) {

        return ResponseEntity.ok(
                orderService.addOrder(order));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {

        return ResponseEntity.ok(
                orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getOrderById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody Order order) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, order));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Order> partialUpdate(
            @PathVariable Long id,
            @RequestBody Order order) {

        return ResponseEntity.ok(
                orderService.partialUpdate(id, order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.ok(
                "Order deleted successfully");
    }

    @GetMapping("/customer/{customerName}")
    public ResponseEntity<List<Order>> findByCustomer(
            @PathVariable String customerName) {

        return ResponseEntity.ok(
                orderService.findByCustomerName(
                        customerName));
    }

    @GetMapping("/food/{foodItem}")
    public ResponseEntity<List<Order>> findByFood(
            @PathVariable String foodItem) {

        return ResponseEntity.ok(
                orderService.findByFoodItem(foodItem));
    }

    @GetMapping("/price/{price}")
    public ResponseEntity<List<Order>> findByPrice(
            @PathVariable Double price) {

        return ResponseEntity.ok(
                orderService.findByPrice(price));
    }

    @GetMapping("/bill/{id}")
    public ResponseEntity<String> generateBill(
            @PathVariable Long id) {

        Double total = orderService.generateBill(id);

        return ResponseEntity.ok(
                "Total Bill Amount = ₹" + total);
    }
}
