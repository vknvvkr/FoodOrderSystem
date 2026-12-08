package org.example;

import javax.swing.*;
import org.example.infrastructure.datasource.DatabaseConfig;
import org.example.infrastructure.repository.*;
import org.example.application.usecase.*;
import org.example.presentation.controller.BookingController;
import org.example.presentation.ui.MainFrame;

public class Main {

    public static void main(String[] args) {

        new Thread(() -> {

            try {
                DatabaseConfig db = new DatabaseConfig();

                AuthService auth = new AuthService(
                        new CustomerRepositoryImpl(db));

                BookingService service = new BookingService(
                        new BookingRepositoryImpl(db));

                BookingController controller =
                        new BookingController(auth, service);

                SwingUtilities.invokeLater(() ->
                        new MainFrame(controller).setVisible(true));

            } catch (Exception e) {
                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(null,
                                e.getMessage()));
            }

        }).start();
    }
}