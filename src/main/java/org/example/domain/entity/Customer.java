package org.example.domain.entity;

import java.util.ArrayList;

public class Customer extends User {
    private ArrayList<Booking> bookings = new ArrayList<>();

    public Customer(String name, String login, String password) {
        super(name, login, password);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public void showHistory() {
        for (Booking booking : bookings) {
            booking.showInfo();
        }
    }

    @Override
    public void showInfo() {
        System.out.println("Пользователь: " + getName());
    }
}