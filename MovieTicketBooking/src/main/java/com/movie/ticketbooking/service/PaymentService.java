package com.movie.ticketbooking.service;

import org.springframework.stereotype.Service;

import com.movie.ticketbooking.dto.PaymentRequest;
import com.movie.ticketbooking.entity.Payment;
import com.movie.ticketbooking.entity.Ticket;
import com.movie.ticketbooking.repository.PaymentRepository;
import com.movie.ticketbooking.repository.TicketRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final TicketRepository ticketRepository;


    public PaymentService(PaymentRepository paymentRepository,
                          TicketRepository ticketRepository) {

        this.paymentRepository = paymentRepository;
        this.ticketRepository = ticketRepository;
    }


    // Make Payment
    public Payment makePayment(Long ticketId,
                               PaymentRequest request) {

        // Find ticket
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                    new RuntimeException("Ticket not found"));


        // Calculate total bill
        Double totalAmount = ticket.getTotalAmount();


        // Get payment method
        String method = request.getPaymentMethod();


        // Validate payment method
        if (!method.equalsIgnoreCase("UPI")
                && !method.equalsIgnoreCase("CREDIT_CARD")
                && !method.equalsIgnoreCase("DEBIT_CARD")) {

            throw new RuntimeException(
                    "Invalid payment method. "
                    + "Use UPI, CREDIT_CARD or DEBIT_CARD");
        }


        // Create payment
        Payment payment = new Payment();

        payment.setTicketId(ticketId);

        payment.setAmount(totalAmount);

        payment.setPaymentMethod(method.toUpperCase());

        // Dummy payment
        payment.setPaymentStatus("SUCCESS");


        // Save payment
        return paymentRepository.save(payment);
    }
}