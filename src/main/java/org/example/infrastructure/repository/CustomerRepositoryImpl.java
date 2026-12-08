package org.example.infrastructure.repository;

import java.util.*;
import org.example.domain.entity.Customer;
import org.example.domain.repository.CustomerRepository;
import org.example.infrastructure.datasource.DatabaseConfig;

public class CustomerRepositoryImpl implements CustomerRepository {

    private DatabaseConfig db;

    public CustomerRepositoryImpl(DatabaseConfig db) {
        this.db = db;
    }

    public List<Customer> findAll() throws Exception {

        List<Customer> list = new ArrayList<>();

        try (var c = db.connect();
             var s = c.createStatement();
             var r = s.executeQuery("SELECT * FROM customers")) {

            while (r.next()) {
                list.add(new Customer(
                        r.getString("name"),
                        r.getString("login"),
                        r.getString("password")));
            }
        }

        return list;
    }

    public void add(Customer u) throws Exception {

        try (var c = db.connect();
             var s = c.prepareStatement(
                     "INSERT INTO customers VALUES(?,?,?)")) {

            s.setString(1, u.getLogin());
            s.setString(2, u.getName());
            s.setString(3, u.getPassword());

            s.executeUpdate();
        }
    }
}