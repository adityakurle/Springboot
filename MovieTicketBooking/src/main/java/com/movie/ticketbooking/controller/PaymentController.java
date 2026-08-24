package com.movie.ticketbooking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movie.ticketbooking.dto.PaymentRequest;
import com.movie.ticketbooking.entity.Payment;
import com.movie.ticketbooking.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {

        this.paymentService = paymentService;
    }


    // Make Payment
    @PostMapping("/{ticketId}")
    public ResponseEntity<String> makePayment(

            @PathVariable Long ticketId,

            @Valid @RequestBody PaymentRequest request) {

        Payment payment =
                paymentService.makePayment(ticketId, request);

        return ResponseEntity.ok(

                "================================\n"
                + "     TICKET BOOKED SUCCESSFULLY\n"
                + "================================\n"
                + "Payment ID     : " + payment.getPaymentId() + "\n"
                + "Ticket ID      : " + payment.getTicketId() + "\n"
                + "Amount         : ₹" + payment.getAmount() + "\n"
                + "Payment Method : " + payment.getPaymentMethod() + "\n"
                + "Payment Status : " + payment.getPaymentStatus() + "\n"
                + "================================"
        );
    }
}