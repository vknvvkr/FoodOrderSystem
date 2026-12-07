package com.example.app.presentation.ui;

import com.example.app.application.dto.DishDto;
import com.example.app.presentation.controller.FoodController;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private static final Color PRIMARY = Color.decode("#540979");
    private static final Color ACCENT = Color.decode("#AE00FF");
    private static final Color BACKGROUND = Color.decode("#F5EEFA");
    private static final Color SECONDARY = Color.decode("#E5C8F5");
    private static final Color TEXT = Color.decode("#211329");

    private final FoodController controller;
    private final DefaultListModel<DishDto> model = new DefaultListModel<>();
    private final JList<DishDto> list = new JList<>(model);
    private final JTextField customer = new JTextField("Вика", 10);
    private final JTextField name = new JTextField(10);
    private final JTextField price = new JTextField(6);
    private final JLabel cart = new JLabel();

    public MainFrame(FoodController controller) {
        this.controller = controller;
        setTitle("Ресторан: " + controller.restaurantName());
        setSize(750, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel top = row(new JLabel("Клиент:"), customer);
        JPanel edit = row(new JLabel("Блюдо:"), name, new JLabel("Цена:"), price,
                button("Добавить", () -> { controller.addDish(name.getText(), price.getText()); loadMenu(); }),
                button("Изменить", () -> { controller.updateDish(selected().id(), name.getText(), price.getText()); loadMenu(); }),
                button("Удалить", () -> { controller.deleteDish(selected().id()); loadMenu(); }));
        JButton orderButton = button("Оформить заказ", () -> {
            controller.placeOrder(customer.getText());
            JOptionPane.showMessageDialog(this, "Спасибо за заказ!");
        });
        JPanel order = row(
                button("В корзину", () -> controller.addToCart(selected().id())),
                button("Очистить", controller::clearCart),
                orderButton,
                button("История", this::showOrders),
                button("Удалить заказ", this::deleteOrder));

        JPanel bottom = new JPanel(new GridLayout(3, 1));
        bottom.add(edit);
        bottom.add(order);
        bottom.add(cart);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(list), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        list.addListSelectionListener(e -> {
            DishDto d = list.getSelectedValue();
            if (d != null) {
                name.setText(d.name());
                price.setText(String.valueOf(d.price()));
            }
        });
        cart.setText(controller.cart());
        loadMenu();

        // Оформление
        applyColors(getContentPane());

        top.setBackground(PRIMARY);
        top.getComponent(0).setForeground(Color.WHITE);
        orderButton.setBackground(ACCENT);
        orderButton.setForeground(Color.WHITE);

        list.setBackground(BACKGROUND);
        list.setForeground(TEXT);
        list.setSelectionBackground(SECONDARY);
        list.setSelectionForeground(PRIMARY);
        list.setFixedCellHeight(30);
        list.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        cart.setHorizontalAlignment(SwingConstants.CENTER);
    }

    private void applyColors(Component c) {
        if (c instanceof JButton button) {
            button.setUI(new BasicButtonUI());
            button.setBackground(SECONDARY);
            button.setForeground(PRIMARY);
            button.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        } else if (c instanceof JPanel) {
            c.setBackground(BACKGROUND);
        } else if (c instanceof JLabel) {
            c.setForeground(TEXT);
        } else if (c instanceof JTextField field) {
            field.setBackground(Color.WHITE);
            field.setForeground(TEXT);
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(SECONDARY, 2),
                    BorderFactory.createEmptyBorder(3, 5, 3, 5)));
        }

        if (c instanceof Container container) {
            for (Component child : container.getComponents()) {
                applyColors(child);
            }
        }
    }

    // Многопоточность: меню загружается из БД в отдельном потоке
    private void loadMenu() {
        setTitle("Загрузка меню...");
        new Thread(() -> {
            try {
                List<DishDto> dishes = controller.menu();
                SwingUtilities.invokeLater(() -> {
                    model.clear();
                    for (DishDto d : dishes) model.addElement(d);
                    setTitle("Ресторан: " + controller.restaurantName());
                });
            } catch (RuntimeException e) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, e.getMessage()));
            }
        }).start();
    }

    private DishDto selected() {
        DishDto d = list.getSelectedValue();
        if (d == null) throw new IllegalArgumentException("Выберите блюдо");
        return d;
    }

    private void showOrders() {
        String text = String.join("\n", controller.orders());
        JOptionPane.showMessageDialog(this, text.isEmpty() ? "Заказов нет" : text);
    }

    private void deleteOrder() {
        String number = JOptionPane.showInputDialog(this, "Номер заказа:");
        if (number != null) controller.deleteOrder(number);
    }

    private JPanel row(Component... items) {
        JPanel panel = new JPanel();
        for (Component c : items) panel.add(c);
        return panel;
    }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> {
            try {
                action.run();
                cart.setText(controller.cart());
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        return b;
    }
}