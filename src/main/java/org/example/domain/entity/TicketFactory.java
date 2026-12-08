package org.example.domain.entity;

public class TicketFactory {

    public Ticket create(Movie movie, Seat seat) {
        return new StandardTicket(movie, seat);
    }
}