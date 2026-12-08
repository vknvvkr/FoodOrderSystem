package org.example.domain.entity;

public record BookingData(
        int id,
        String login,
        String movie,
        int seat,
        boolean paid,
        boolean cancelled
) {}