package org.example.domain.entity;

public class StandardTicket extends Ticket {

    public StandardTicket(Movie movie, Seat seat) {
        super(movie, seat, 2000);
    }

    @Override
    public void showInfo() {
        System.out.println("Фильм: " + movie.getTitle());
        System.out.println("Место: " + seat.getNumber());
        System.out.println("Цена: " + price + " тенге");
    }
}