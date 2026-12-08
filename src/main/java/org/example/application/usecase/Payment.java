package org.example.application.usecase;

import org.example.domain.entity.Booking;

public class Payment {

    public void pay(Booking booking) throws Exception {
        booking.pay();
    }
}