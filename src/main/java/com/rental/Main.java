package com.rental;

import com.rental.service.RentalService;
import com.rental.ui.ConsoleUI;

/**
 * Главный класс приложения
 * Точка входа в систему аренды жилья
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Система аренды жилья ===");
        RentalService service = new RentalService();
        ConsoleUI ui = new ConsoleUI(service);
        System.out.println("Добро пожаловать в систему аренды жилья!");
        ui.run();
    }
}

