package org.example.domain.entity;

public abstract class Ticket {
    protected Movie movie;
    protected Seat seat;
    protected int price;

    public Ticket(Movie movie, Seat seat, int price) {
        this.movie = movie;
        this.seat = seat;
        this.price = price;
    }

    public Movie getMovie() {
        return movie;
    }

    public Seat getSeat() {
        return seat;
    }

    public int getPrice() {
        return price;
    }

    public abstract void showInfo();
}