package com.movie.ticketbooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.movie.ticketbooking.entity.Ticket;
import com.movie.ticketbooking.repository.TicketRepository;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    // Book ticket
    public Ticket bookTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    // View all tickets
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    // Find ticket by ID
    public Ticket getTicketById(Long id) {

        return ticketRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Ticket not found"));
    }

    // Update ticket
    public Ticket updateTicket(Long id, Ticket ticket) {

        Ticket existingTicket = getTicketById(id);

        existingTicket.setMovieName(ticket.getMovieName());
        existingTicket.setCustomerName(ticket.getCustomerName());
        existingTicket.setSeatNumber(ticket.getSeatNumber());
        existingTicket.setTicketPrice(ticket.getTicketPrice());

        return ticketRepository.save(existingTicket);
    }

    // Delete ticket
    public void deleteTicket(Long id) {

        Ticket ticket = getTicketById(id);

        ticketRepository.delete(ticket);
    }

    // Find tickets by movie name
    public List<Ticket> findByMovieName(String movieName) {

        return ticketRepository.findByMovieName(movieName);
    }
}
