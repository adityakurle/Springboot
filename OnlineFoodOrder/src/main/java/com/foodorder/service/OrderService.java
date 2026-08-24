package com.foodorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.foodorder.entity.Order;
import com.foodorder.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order addOrder(Order order) {

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, Order order) {

        Order existingOrder = getOrderById(id);

        existingOrder.setCustomerName(
                order.getCustomerName());

        existingOrder.setFoodItem(
                order.getFoodItem());

        existingOrder.setQuantity(
                order.getQuantity());

        existingOrder.setPrice(
                order.getPrice());

        return orderRepository.save(existingOrder);
    }

    public Order partialUpdate(Long id, Order order) {

        Order existingOrder = getOrderById(id);

        if (order.getCustomerName() != null) {
            existingOrder.setCustomerName(
                    order.getCustomerName());
        }

        if (order.getFoodItem() != null) {
            existingOrder.setFoodItem(
                    order.getFoodItem());
        }

        if (order.getQuantity() > 0) {
            existingOrder.setQuantity(
                    order.getQuantity());
        }

        if (order.getPrice() != null) {
            existingOrder.setPrice(
                    order.getPrice());
        }

        return orderRepository.save(existingOrder);
    }

    public void deleteOrder(Long id) {

        Order existingOrder = getOrderById(id);

        orderRepository.delete(existingOrder);
    }

    public List<Order> findByCustomerName(
            String customerName) {

        return orderRepository
                .findByCustomerName(customerName);
    }

    public List<Order> findByFoodItem(
            String foodItem) {

        return orderRepository
                .findByFoodItemContainingIgnoreCase(foodItem);
    }

    public List<Order> findByPrice(Double price) {

        return orderRepository
                .findByPriceLessThanEqual(price);
    }

    public Double generateBill(Long id) {

        Order order = getOrderById(id);

        return order.getTotalAmount();
    }
}
