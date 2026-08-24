package com.foodorder.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.foodorder.entity.Order;
import com.foodorder.entity.Payment;
import com.foodorder.repository.OrderRepository;
import com.foodorder.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderRepository orderRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // Make payment and confirm order after successful payment
    @Transactional
    public Payment makePayment(Payment payment) {

        // Find the order
        Order order = orderRepository.findById(payment.getOrderId())
                .orElseThrow(() ->
                    new RuntimeException("Order not found"));

        // Set payment amount equal to order total amount
        payment.setAmount(order.getTotalAmount());

        // Get payment method
        String method = payment.getPaymentMethod();

        // Validate payment method
        if (method == null ||
            (!method.equalsIgnoreCase("UPI")
            && !method.equalsIgnoreCase("CREDIT_CARD")
            && !method.equalsIgnoreCase("COD"))) {

            throw new RuntimeException(
                    "Invalid payment method. Use UPI, CREDIT_CARD or COD");
        }

        // Payment successful
        payment.setPaymentStatus("SUCCESS");

        // Confirm the order
        order.setOrderStatus("CONFIRMED");

        // Save updated order
        orderRepository.save(order);

        // Save payment
        return paymentRepository.save(payment);
    }

    // Confirm order after successful payment
    @Transactional
    public Payment confirmOrderAfterSuccessfulPayment(Long paymentId) {

        // Find payment
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                    new RuntimeException("Payment not found"));

        // Check whether payment is successful
        if (!"SUCCESS".equalsIgnoreCase(payment.getPaymentStatus())) {
            throw new RuntimeException(
                    "Payment is not successful. Order cannot be confirmed");
        }

        // Find the related order
        Order order = orderRepository.findById(payment.getOrderId())
                .orElseThrow(() ->
                    new RuntimeException("Order not found"));

        // Confirm the order
        order.setOrderStatus("CONFIRMED");

        // Save the confirmed order
        orderRepository.save(order);

        // Return payment
        return payment;
    }

    // Get all payments
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    // Get payment by ID
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Payment not found"));
    }

    // Get payments by order ID
    public List<Payment> getPaymentsByOrderId(Long orderId) {

        return paymentRepository.findByOrderId(orderId);
    }

    // Get payments by payment method
    public List<Payment> getPaymentsByMethod(String method) {

        return paymentRepository.findByPaymentMethod(method);
    }

    // Get all successful payments
    public List<Payment> getSuccessfulPayments() {

        return paymentRepository.findByPaymentStatus("SUCCESS");
    }
}