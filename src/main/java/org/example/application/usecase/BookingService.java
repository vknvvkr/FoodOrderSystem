package org.example.application.usecase;

import java.util.*;
import org.example.domain.entity.*;
import org.example.domain.repository.BookingRepository;
import org.example.application.dto.BookingDto;

public class BookingService implements BookingUseCase {

    private Cinema cinema;
    private BookingRepository repo;
    private Payment payment = new Payment();
    private TicketFactory factory = new TicketFactory();
    private Set<Integer> occupied = new HashSet<>();

    public BookingService(BookingRepository repo) throws Exception {
        this.repo = repo;

        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Аватар", "Фантастика", 160));
        movies.add(new Movie("Титаник", "Мелодрама", 195));
        movies.add(new Movie("Интерстеллар", "Фантастика", 169));

        cinema = new Cinema("Мой кинотеатр", movies);

        for (BookingData b : repo.findAll()) {
            if (!b.cancelled()) {
                occupied.add(b.seat());
                cinema.getHall().getSeat(b.seat()).book();
            }
        }
    }

    // Список фильмов
    public List<String> movies() {
        List<String> list = new ArrayList<>();

        for (Movie movie : cinema.getMovies()) {
            list.add(movie.getTitle());
        }

        return list;
    }

    // Свободные места
    public List<Integer> seats() {
        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            if (!occupied.contains(i)) {
                list.add(i);
            }
        }

        return list;
    }

    // История бронирований
    public List<BookingDto> history(Customer c) throws Exception {
        List<BookingDto> list = new ArrayList<>();

        for (BookingData b : repo.findAll()) {
            if (b.login().equals(c.getLogin())) {

                String status = b.cancelled() ? "Отменено"
                        : b.paid() ? "Оплачено" : "Ожидает оплаты";

                list.add(new BookingDto(
                        b.id(), b.movie(), b.seat(), status));
            }
        }

        return list;
    }

    // Бронирование билета
    public void book(Customer c, int movie, int number)
            throws Exception {

        Seat seat = cinema.getHall().getSeat(number);

        if (seat == null || occupied.contains(number)) {
            throw new Exception("Место недоступно");
        }

        if (movie < 0 || movie >= cinema.getMovies().size()) {
            throw new Exception("Фильм не найден");
        }

        Ticket ticket = factory.create(
                cinema.getMovies().get(movie), seat);

        Booking b = new Booking(c, ticket);

        b.setId(repo.add(c.getLogin(), b));

        seat.book();
        occupied.add(number);
        c.addBooking(b);
    }

    // Поиск своего бронирования
    private BookingData find(Customer c, int id) throws Exception {

        for (BookingData b : repo.findAll()) {
            if (b.id() == id && b.login().equals(c.getLogin())) {
                return b;
            }
        }

        throw new Exception("Бронирование не найдено");
    }

    // Получение данных бронирования
    private Booking restore(Customer c, BookingData d) {

        Movie movie = cinema.getMovies()
                .get(movies().indexOf(d.movie()));

        Booking b = new Booking(c,
                factory.create(movie, new Seat(d.seat())));

        b.restore(d.paid(), d.cancelled());

        return b;
    }

    // Оплата билета
    public void pay(Customer c, int id) throws Exception {

        BookingData d = find(c, id);
        Booking b = restore(c, d);

        payment.pay(b);

        repo.update(id, true, false);
    }

    // Отмена любого активного бронирования
    public void cancel(Customer c, int id) throws Exception {

        BookingData d = find(c, id);
        Booking b = restore(c, d);

        b.cancel();

        repo.update(id, false, true);

        occupied.remove(d.seat());
        cinema.getHall().getSeat(d.seat()).release();
    }

    // Удаление бронирования
    public void delete(Customer c, int id) throws Exception {

        BookingData d = find(c, id);

        repo.delete(id);

        if (!d.cancelled()) {
            occupied.remove(d.seat());
            cinema.getHall().getSeat(d.seat()).release();
        }
    }
}