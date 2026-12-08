package org.example.domain.entity;

public class Seat {
    private int number;
    private boolean booked;

    public Seat(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book() throws Exception {
        if (booked) {
            throw new Exception("Место уже занято");
        }
        booked = true;
    }

    public void release() {
        booked = false;
    }
}