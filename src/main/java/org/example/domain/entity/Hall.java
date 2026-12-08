package org.example.domain.entity;

import java.util.ArrayList;

public class Hall {
    private ArrayList<Seat> seats = new ArrayList<>();

    public Hall(int count) {
        for (int i = 1; i <= count; i++) {
            seats.add(new Seat(i));
        }
    }

    public Seat getSeat(int number) {
        if (number < 1 || number > seats.size()) {
            return null;
        }
        return seats.get(number - 1);
    }

    public void showSeats() {
        for (Seat seat : seats) {
            System.out.println(seat.getNumber() + " — "
                    + (seat.isBooked() ? "занято" : "свободно"));
        }
    }
}