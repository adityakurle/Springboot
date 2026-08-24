package com.movie.ticketbooking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @NotBlank(message = "Movie name is required")
    private String movieName;

    @NotBlank(message = "Customer name cannot be empty")
    private String customerName;

    private String seatNumber;

    @NotNull(message = "Ticket price is required")
    @Positive(message = "Ticket price must be positive")
    private Double ticketPrice;

    @NotNull(message = "Number of tickets is required")
    @Positive(message = "Number of tickets must be positive")
    private Integer numberOfTickets;


    // Default constructor
    public Ticket() {

    }


    // Parameterized constructor
    public Ticket(Long ticketId,
                  String movieName,
                  String customerName,
                  String seatNumber,
                  Double ticketPrice,
                  Integer numberOfTickets) {

        this.ticketId = ticketId;
        this.movieName = movieName;
        this.customerName = customerName;
        this.seatNumber = seatNumber;
        this.ticketPrice = ticketPrice;
        this.numberOfTickets = numberOfTickets;
    }


    // Get Ticket ID
    public Long getTicketId() {
        return ticketId;
    }

    // Set Ticket ID
    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }


    // Get Movie Name
    public String getMovieName() {
        return movieName;
    }

    // Set Movie Name
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }


    // Get Customer Name
    public String getCustomerName() {
        return customerName;
    }

    // Set Customer Name
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }


    // Get Seat Number
    public String getSeatNumber() {
        return seatNumber;
    }

    // Set Seat Number
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }


    // Get Ticket Price
    public Double getTicketPrice() {
        return ticketPrice;
    }

    // Set Ticket Price
    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }


    // Get Number Of Tickets
    public Integer getNumberOfTickets() {
        return numberOfTickets;
    }

    // Set Number Of Tickets
    public void setNumberOfTickets(Integer numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }


    // Calculate Total Bill
    public Double getTotalAmount() {

        return ticketPrice * numberOfTickets;
    }

}
