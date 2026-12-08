package org.example.domain.entity;

public class Booking {
    private int id;
    private Customer customer;
    private Ticket ticket;
    private boolean paid;
    private boolean cancelled;

    public Booking(Customer customer, Ticket ticket) {
        this.customer = customer;
        this.ticket = ticket;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void restore(boolean paid, boolean cancelled) {
        this.paid = paid;
        this.cancelled = cancelled;
    }

    public void pay() throws Exception {
        if (cancelled) {
            throw new Exception("Бронирование отменено");
        }

        if (paid) {
            throw new Exception("Билет уже оплачен");
        }

        paid = true;
    }

    public void cancel() throws Exception {
        if (cancelled) {
            throw new Exception("Бронирование уже отменено");
        }

        cancelled = true;
        paid = false;
        ticket.getSeat().release();
    }

    public void showInfo() {
        ticket.showInfo();

        if (cancelled) {
            System.out.println("Отменено");
        } else if (paid) {
            System.out.println("Оплачено");
        } else {
            System.out.println("Ожидает оплаты");
        }
    }
}