package com.example.app;

import com.example.app.application.usecase.FoodService;
import com.example.app.infrastructure.datasource.DatabaseConfig;
import com.example.app.infrastructure.repository.*;
import com.example.app.presentation.controller.FoodController;
import com.example.app.presentation.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig db = new DatabaseConfig();
        FoodService service = new FoodService(new DishRepositoryImpl(db), new OrderRepositoryImpl(db));
        SwingUtilities.invokeLater(() -> new MainFrame(new FoodController(service)).setVisible(true));
    }
}
