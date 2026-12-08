package org.example.domain.repository;

import org.example.domain.entity.Customer;
import java.util.List;

public interface CustomerRepository {

    List<Customer> findAll() throws Exception;

    void add(Customer customer) throws Exception;
}