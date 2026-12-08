package org.example.original;

import java.util.ArrayList;
import java.util.Scanner;

abstract class User {
    private String name;
    private String login;
    private String password;

    public User(String name, String login, String password) {
        this.name = name;
        this.login = login;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public abstract void showInfo();
}

class Customer extends User {
    private ArrayList<Booking> bookings = new ArrayList<>();

    public Customer(String name, String login, String password) {
        super(name, login, password);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public void showHistory() {
        if (bookings.isEmpty()) {
            System.out.println("История бронирований пуста");
        }

        for (Booking booking : bookings) {
            booking.showInfo();
        }
    }

    @Override
    public void showInfo() {
        System.out.println("Пользователь: " + getName());
        System.out.println("Логин: " + getLogin());
    }
}

class AuthService {
    private ArrayList<Customer> customers = new ArrayList<>();

    public void register(String name, String login, String password)
            throws Exception {
        for (Customer customer : customers) {
            if (customer.getLogin().equals(login)) {
                throw new Exception("Такой логин уже существует");
            }
        }

        if (name.isEmpty() || login.isEmpty() || password.isEmpty()) {
            throw new Exception("Заполните все поля");
        }

        customers.add(new Customer(name, login, password));
        System.out.println("Регистрация успешна");
    }

    public Customer login(String login, String password)
            throws Exception {
        for (Customer customer : customers) {
            if (customer.getLogin().equals(login)
                    && customer.getPassword().equals(password)) {
                return customer;
            }
        }

        throw new Exception("Неверный логин или пароль");
    }
}

class Movie {
    private String title;
    private String genre;
    private int duration;

    public Movie(String title, String genre, int duration) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void showInfo() {
        System.out.println(title + " | " + genre
                + " | " + duration + " минут");
    }
}

class Seat {
    private int number;
    private boolean booked;

    public Seat(int number) {
        this.number = number;
        booked = false;
    }

    public int getNumber() {
        return number;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book() throws Exception {
        if (booked) {
            throw new Exception("Это место уже занято");
        }

        booked = true;
    }

    public void release() {
        booked = false;
    }
}

class Hall {
    private ArrayList<Seat> seats = new ArrayList<>();

    public Hall(int count) {
        for (int i = 1; i <= count; i++) {
            seats.add(new Seat(i));
        }
    }

    public Seat getSeat(int number) {
        if (number < 1 || number > seats.size()) {
            return null;
        }

        return seats.get(number - 1);
    }

    public void showSeats() {
        for (Seat seat : seats) {
            String status = seat.isBooked() ? "занято" : "свободно";
            System.out.println("Место " + seat.getNumber()
                    + " — " + status);
        }
    }
}

class Cinema {
    private String name;
    private Hall hall;
    private ArrayList<Movie> movies;

    public Cinema(String name, ArrayList<Movie> movies) {
        this.name = name;
        this.movies = movies;
        hall = new Hall(10);
    }

    public Hall getHall() {
        return hall;
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public void showInfo() {
        System.out.println("Кинотеатр: " + name);
    }
}

abstract class Ticket {
    protected Movie movie;
    protected Seat seat;
    protected int price;

    public Ticket(Movie movie, Seat seat, int price) {
        this.movie = movie;
        this.seat = seat;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public abstract void showInfo();
}

class StandardTicket extends Ticket {
    public StandardTicket(Movie movie, Seat seat) {
        super(movie, seat, 2000);
    }

    @Override
    public void showInfo() {
        System.out.println("Фильм: " + movie.getTitle());
        System.out.println("Место: " + seat.getNumber());
        System.out.println("Цена: " + price + " тенге");
    }
}

class Booking {
    private Customer customer;
    private Ticket ticket;
    private boolean paid;
    private boolean cancelled;

    public Booking(Customer customer, Ticket ticket) {
        this.customer = customer;
        this.ticket = ticket;
        paid = false;
        cancelled = false;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void pay() throws Exception {
        if (cancelled) {
            throw new Exception("Бронирование отменено");
        }

        if (paid) {
            throw new Exception("Билет уже оплачен");
        }

        paid = true;
        System.out.println("Оплата прошла успешно");
    }

    public void cancel() throws Exception {
        if (paid) {
            throw new Exception("Оплаченный билет нельзя отменить");
        }

        if (cancelled) {
            throw new Exception("Бронирование уже отменено");
        }

        cancelled = true;
        ticket.seat.release();
        System.out.println("Бронирование отменено");
    }

    public void showInfo() {
        ticket.showInfo();

        if (cancelled) {
            System.out.println("Статус: отменено");
        } else if (paid) {
            System.out.println("Статус: оплачено");
        } else {
            System.out.println("Статус: ожидает оплаты");
        }

        System.out.println("--------------------");
    }
}

class Payment {
    public void pay(Booking booking) throws Exception {
        booking.pay();
    }
}

class BookingService {
    private Cinema cinema;
    private Payment payment = new Payment();

    public BookingService() {
        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Аватар", "Фантастика", 160));
        movies.add(new Movie("Титаник", "Мелодрама", 195));
        movies.add(new Movie("Интерстеллар", "Фантастика", 169));

        cinema = new Cinema("Мой кинотеатр", movies);
    }

    public void showMovies() {
        ArrayList<Movie> movies = cinema.getMovies();

        for (int i = 0; i < movies.size(); i++) {
            System.out.print((i + 1) + ". ");
            movies.get(i).showInfo();
        }
    }

    public void showSeats() {
        cinema.getHall().showSeats();
    }

    public void bookTicket(Customer customer, int movieNumber,
                           int seatNumber) throws Exception {
        ArrayList<Movie> movies = cinema.getMovies();

        if (movieNumber < 1 || movieNumber > movies.size()) {
            throw new Exception("Такого фильма нет");
        }

        Seat seat = cinema.getHall().getSeat(seatNumber);

        if (seat == null) {
            throw new Exception("Такого места нет");
        }

        seat.book();

        Ticket ticket = new StandardTicket(
                movies.get(movieNumber - 1), seat);

        Booking booking = new Booking(customer, ticket);
        customer.addBooking(booking);

        System.out.println("Билет забронирован");
        System.out.println("Теперь его нужно оплатить");
        ticket.showInfo();
    }

    public void payTicket(Customer customer, int number)
            throws Exception {
        ArrayList<Booking> bookings = customer.getBookings();

        if (number < 1 || number > bookings.size()) {
            throw new Exception("Неверный номер бронирования");
        }

        payment.pay(bookings.get(number - 1));
    }

    public void cancelTicket(Customer customer, int number)
            throws Exception {
        ArrayList<Booking> bookings = customer.getBookings();

        if (number < 1 || number > bookings.size()) {
            throw new Exception("Неверный номер бронирования");
        }

        bookings.get(number - 1).cancel();
    }

    public void showHistory(Customer customer) {
        customer.showHistory();
    }
}

class CinemaApp {
    private Scanner scanner = new Scanner(System.in);
    private AuthService authService = new AuthService();
    private BookingService bookingService = new BookingService();

    public void start() {
        while (true) {
            System.out.println("\n1. Регистрация");
            System.out.println("2. Вход");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            try {
                if (choice.equals("1")) {
                    register();
                } else if (choice.equals("2")) {
                    Customer customer = login();

                    if (customer != null) {
                        userMenu(customer);
                    }
                } else if (choice.equals("0")) {
                    System.out.println("Программа завершена");
                    break;
                } else {
                    System.out.println("Неверный пункт меню");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void register() throws Exception {
        System.out.print("Имя: ");
        String name = scanner.nextLine();

        System.out.print("Логин: ");
        String login = scanner.nextLine();

        System.out.print("Пароль: ");
        String password = scanner.nextLine();

        authService.register(name, login, password);
    }

    private Customer login() throws Exception {
        System.out.print("Логин: ");
        String login = scanner.nextLine();

        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        return authService.login(login, password);
    }

    private void userMenu(Customer customer) {
        while (true) {
            System.out.println("\n1. Фильмы");
            System.out.println("2. Свободные места");
            System.out.println("3. Забронировать билет");
            System.out.println("4. Оплатить билет");
            System.out.println("5. Отменить бронирование");
            System.out.println("6. История");
            System.out.println("0. Выйти из аккаунта");
            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();

            try {
                if (choice.equals("1")) {
                    bookingService.showMovies();
                } else if (choice.equals("2")) {
                    bookingService.showSeats();
                } else if (choice.equals("3")) {
                    bookingService.showMovies();

                    System.out.print("Номер фильма: ");
                    int movie = Integer.parseInt(scanner.nextLine());

                    bookingService.showSeats();

                    System.out.print("Номер места: ");
                    int seat = Integer.parseInt(scanner.nextLine());

                    bookingService.bookTicket(customer, movie, seat);
                } else if (choice.equals("4")) {
                    customer.showHistory();

                    System.out.print("Номер бронирования: ");
                    int number = Integer.parseInt(scanner.nextLine());

                    bookingService.payTicket(customer, number);
                } else if (choice.equals("5")) {
                    customer.showHistory();

                    System.out.print("Номер бронирования: ");
                    int number = Integer.parseInt(scanner.nextLine());

                    bookingService.cancelTicket(customer, number);
                } else if (choice.equals("6")) {
                    bookingService.showHistory(customer);
                } else if (choice.equals("0")) {
                    break;
                } else {
                    System.out.println("Неверный пункт меню");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CinemaApp app = new CinemaApp();
        app.start();
    }
}