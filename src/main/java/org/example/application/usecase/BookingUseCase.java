package org.example.application.usecase;

import java.util.List;
import org.example.domain.entity.Customer;
import org.example.application.dto.BookingDto;

public interface BookingUseCase {

    List<String> movies();

    List<Integer> seats();

    List<BookingDto> history(Customer c) throws Exception;

    void book(Customer c, int movie, int seat) throws Exception;

    void pay(Customer c, int id) throws Exception;

    void cancel(Customer c, int id) throws Exception;

    void delete(Customer c, int id) throws Exception;
}