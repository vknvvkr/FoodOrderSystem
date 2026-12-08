package org.example.presentation.controller;

import java.util.List;
import org.example.application.usecase.*;
import org.example.application.dto.BookingDto;
import org.example.domain.entity.Customer;

public class BookingController {

    private AuthService auth;
    private BookingUseCase service;
    private Customer user;

    public BookingController(AuthService auth,
                             BookingUseCase service) {
        this.auth = auth;
        this.service = service;
    }

    public void register(String n, String l, String p)
            throws Exception {
        auth.register(n, l, p);
    }

    public void login(String l, String p) throws Exception {
        user = auth.login(l, p);
    }

    public void logout() {
        user = null;
    }

    public List<String> movies() {
        return service.movies();
    }

    public List<Integer> seats() {
        return service.seats();
    }

    public List<BookingDto> history() throws Exception {
        return service.history(user);
    }

    public void book(int m, int s) throws Exception {
        service.book(user, m, s);
    }

    public void pay(int id) throws Exception {
        service.pay(user, id);
    }

    public void cancel(int id) throws Exception {
        service.cancel(user, id);
    }

    public void delete(int id) throws Exception {
        service.delete(user, id);
    }
}