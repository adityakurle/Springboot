package com.foodorder.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.entity.Payment;
import com.foodorder.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public Payment makePayment(@RequestBody Payment payment) {
        return paymentService.makePayment(payment);
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @GetMapping("/order/{orderId}")
    public List<Payment> getPaymentsByOrderId(
            @PathVariable Long orderId) {

        return paymentService.getPaymentsByOrderId(orderId);
    }

    @GetMapping("/method/{method}")
    public List<Payment> getPaymentsByMethod(
            @PathVariable String method) {

        return paymentService.getPaymentsByMethod(method);
    }

    @GetMapping("/successful")
    public List<Payment> getSuccessfulPayments() {
        return paymentService.getSuccessfulPayments();
    }
}