package com.movie.ticketbooking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private Long ticketId;

    private Double amount;

    private String paymentMethod;

    private String paymentStatus;


    // Default constructor
    public Payment() {

    }


    // Parameterized constructor
    public Payment(Long paymentId,
                   Long ticketId,
                   Double amount,
                   String paymentMethod,
                   String paymentStatus) {

        this.paymentId = paymentId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }


    // Get Payment ID
    public Long getPaymentId() {
        return paymentId;
    }

    // Set Payment ID
    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }


    // Get Ticket ID
    public Long getTicketId() {
        return ticketId;
    }

    // Set Ticket ID
    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }


    // Get Amount
    public Double getAmount() {
        return amount;
    }

    // Set Amount
    public void setAmount(Double amount) {
        this.amount = amount;
    }


    // Get Payment Method
    public String getPaymentMethod() {
        return paymentMethod;
    }

    // Set Payment Method
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }


    // Get Payment Status
    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Set Payment Status
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}