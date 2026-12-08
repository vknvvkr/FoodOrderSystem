package org.example.application.dto;

public record BookingDto(
        int id,
        String movie,
        int seat,
        String status
) {
    @Override
    public String toString() {
        return id + " | " + movie
                + " | Место " + seat
                + " | " + status;
    }
}