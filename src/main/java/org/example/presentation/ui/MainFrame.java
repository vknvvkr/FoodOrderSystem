package org.example.presentation.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import org.example.presentation.controller.BookingController;
import org.example.application.dto.BookingDto;

public class MainFrame extends JFrame {

    private BookingController controller;

    private Color pink = new Color(219, 100, 150);
    private Color darkPink = new Color(169, 50, 101);
    private Color lightPink = new Color(255, 240, 245);
    private Color softPink = new Color(245, 196, 217);

    private JTextField name = new JTextField(15);
    private JTextField login = new JTextField(15);
    private JPasswordField password = new JPasswordField(15);

    private JComboBox<String> movies = new JComboBox<>();
    private JComboBox<Integer> seats = new JComboBox<>();

    private DefaultListModel<BookingDto> model =
            new DefaultListModel<>();

    private JList<BookingDto> history = new JList<>(model);

    public MainFrame(BookingController controller) {
        this.controller = controller;

        setTitle("Cinema");
        setSize(850, 650);
        setMinimumSize(new Dimension(750, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        authPanel();
    }

    interface Action {
        void run() throws Exception;
    }

    // Оформление кнопок
    private JButton button(String text, Action action) {

        JButton b = new JButton(text);

        b.setBackground(pink);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 15, 10, 15));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);

        b.addActionListener(e -> {
            try {
                action.run();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, ex.getMessage());
            }
        });

        return b;
    }

    // Оформление текста
    private JLabel label(String text, int size) {

        JLabel l = new JLabel(text);

        l.setForeground(darkPink);
        l.setFont(new Font("Segoe UI", Font.BOLD, size));

        return l;
    }

    // Оформление панелей
    private JPanel panel(LayoutManager layout) {

        JPanel p = new JPanel(layout);
        p.setBackground(lightPink);
        p.setBorder(new EmptyBorder(12, 12, 12, 12));

        return p;
    }

    // Заголовок
    private JPanel header() {

        JPanel p = new JPanel(new GridLayout(2, 1));

        p.setBackground(darkPink);
        p.setBorder(new EmptyBorder(12, 10, 12, 10));

        JLabel title = new JLabel(
                "CINEMA", SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Система бронирования билетов",
                SwingConstants.CENTER);

        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        p.add(title);
        p.add(subtitle);

        return p;
    }

    // Регистрация и авторизация
    private void authPanel() {

        JPanel root = panel(new BorderLayout(10, 10));
        root.add(header(), BorderLayout.NORTH);

        JPanel center = panel(new GridBagLayout());

        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));

        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(15, 25, 15, 25));

        form.add(label("Авторизация", 23));

        form.add(label("Имя", 14));
        form.add(name);

        form.add(label("Логин", 14));
        form.add(login);

        form.add(label("Пароль", 14));
        form.add(password);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setBackground(Color.WHITE);

        buttons.add(button("Регистрация", () -> {

            controller.register(
                    name.getText(),
                    login.getText(),
                    new String(password.getPassword()));

            JOptionPane.showMessageDialog(
                    this, "Регистрация успешна");
        }));

        buttons.add(button("Войти", () -> {

            controller.login(
                    login.getText(),
                    new String(password.getPassword()));

            password.setText("");
            bookingPanel();
        }));

        form.add(buttons);

        center.add(form);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);

        root.add(scroll, BorderLayout.CENTER);

        setContentPane(root);
        revalidate();
        repaint();
    }

    // Выбор билета
    private int selected() throws Exception {

        if (history.getSelectedValue() == null) {
            throw new Exception("Выберите билет из списка");
        }

        return history.getSelectedValue().id();
    }

    // Обновление информации
    private void refresh() throws Exception {

        seats.removeAllItems();

        for (int s : controller.seats()) {
            seats.addItem(s);
        }

        model.clear();

        for (BookingDto b : controller.history()) {
            model.addElement(b);
        }
    }

    // Основное окно кинотеатра
    private void bookingPanel() throws Exception {

        JPanel root = panel(new BorderLayout(10, 10));
        root.add(header(), BorderLayout.NORTH);

        JPanel content = panel(new BorderLayout(10, 10));

        JPanel booking = new JPanel(
                new GridLayout(0, 2, 10, 10));

        booking.setBackground(Color.WHITE);
        booking.setBorder(new EmptyBorder(15, 15, 15, 15));

        movies.removeAllItems();

        for (String m : controller.movies()) {
            movies.addItem(m);
        }

        movies.setBackground(lightPink);
        seats.setBackground(lightPink);

        booking.add(label("Выберите фильм", 15));
        booking.add(movies);

        booking.add(label("Выберите место", 15));
        booking.add(seats);

        booking.add(label("Стоимость билета", 15));
        booking.add(label("2000 тенге", 20));

        booking.add(label("Бронирование", 15));

        booking.add(button("Забронировать", () -> {

            if (seats.getSelectedItem() == null) {
                throw new Exception("Нет свободных мест");
            }

            controller.book(
                    movies.getSelectedIndex(),
                    (Integer) seats.getSelectedItem());

            refresh();

            JOptionPane.showMessageDialog(
                    this, "Билет успешно забронирован");
        }));

        content.add(booking, BorderLayout.NORTH);

        // История бронирований
        JPanel tickets = panel(new BorderLayout(8, 8));

        tickets.add(label("Мои билеты", 22),
                BorderLayout.NORTH);

        history.setBackground(Color.WHITE);
        history.setForeground(darkPink);
        history.setSelectionBackground(softPink);
        history.setSelectionForeground(darkPink);
        history.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        history.setFixedCellHeight(42);

        tickets.add(new JScrollPane(history),
                BorderLayout.CENTER);

        content.add(tickets, BorderLayout.CENTER);

        root.add(content, BorderLayout.CENTER);

        // Кнопки управления
        JPanel bottom = panel(new FlowLayout());

        bottom.add(button("Оплатить", () -> {

            controller.pay(selected());
            refresh();

            JOptionPane.showMessageDialog(
                    this, "Билет успешно оплачен");
        }));

        bottom.add(button("Отменить", () -> {

            controller.cancel(selected());
            refresh();

            JOptionPane.showMessageDialog(
                    this, "Бронирование отменено");
        }));

        bottom.add(button("Удалить", () -> {

            controller.delete(selected());
            refresh();

            JOptionPane.showMessageDialog(
                    this, "Билет удалён");
        }));

        bottom.add(button("Выйти", () -> {

            controller.logout();
            password.setText("");
            authPanel();
        }));

        root.add(bottom, BorderLayout.SOUTH);

        refresh();

        setContentPane(root);
        revalidate();
        repaint();
    }
}