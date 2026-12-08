package org.example.domain.repository;

import org.example.domain.entity.*;
import java.util.List;

public interface BookingRepository {

    List<BookingData> findAll() throws Exception;

    int add(String login, Booking booking) throws Exception;

    void update(int id, boolean paid,
                boolean cancelled) throws Exception;

    void delete(int id) throws Exception;
}