package org.example.application.usecase;

import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import org.example.domain.entity.Customer;
import org.example.domain.repository.CustomerRepository;

public class AuthService {

    private Map<String, Customer> customers = new HashMap<>();
    private CustomerRepository repo;

    public AuthService(CustomerRepository repo) throws Exception {
        this.repo = repo;

        for (Customer c : repo.findAll()) {
            customers.put(c.getLogin(), c);
        }
    }

    private String hash(String password) throws Exception {
        return HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256")
                        .digest(password.getBytes(StandardCharsets.UTF_8))
        );
    }

    public void register(String name, String login,
                         String password) throws Exception {

        if (name.isBlank() || login.isBlank() || password.isBlank()) {
            throw new Exception("Заполните все поля");
        }

        if (customers.containsKey(login)) {
            throw new Exception("Логин уже существует");
        }

        Customer c = new Customer(name, login, hash(password));

        repo.add(c);
        customers.put(login, c);
    }

    public Customer login(String login, String password)
            throws Exception {

        Customer c = customers.get(login);

        if (c == null || !c.getPassword().equals(hash(password))) {
            throw new Exception("Неверный логин или пароль");
        }

        return c;
    }
}