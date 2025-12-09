package com.rental.ui;

import com.rental.model.Apartment;
import com.rental.model.Tenant;
import com.rental.model.Contract;
import com.rental.service.RentalService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Консольный интерфейс пользователя
 */
public class ConsoleUI {
    private RentalService service;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;

    public ConsoleUI(RentalService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addApartment();
                    break;
                case 2:
                    listApartments();
                    break;
                case 3:
                    searchApartmentsByPrice();
                    break;
                case 4:
                    addTenant();
                    break;
                case 5:
                    listTenants();
                    break;
                case 6:
                    filterTenantsByContract();
                    break;
                case 7:
                    addContract();
                    break;
                case 8:
                    listContracts();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Система аренды жилья ===");
        System.out.println("1. Добавить квартиру");
        System.out.println("2. Список всех квартир");
        System.out.println("3. Поиск квартир по цене");
        System.out.println("4. Добавить арендатора");
        System.out.println("5. Список всех арендаторов");
        System.out.println("6. Фильтрация арендаторов по сроку договора");
        System.out.println("7. Создать договор");
        System.out.println("8. Список всех договоров");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private void addApartment() {
        System.out.print("ID квартиры: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Адрес: ");
        String address = scanner.nextLine();
        System.out.print("Цена (руб/мес): ");
        double price = scanner.nextDouble();
        System.out.print("Количество комнат: ");
        int rooms = scanner.nextInt();
        System.out.print("Площадь (кв.м): ");
        double area = scanner.nextDouble();

        Apartment apt = new Apartment(id, address, price, rooms, area);
        service.addApartment(apt);
        System.out.println("Квартира добавлена: " + apt);
    }

    private void listApartments() {
        System.out.println("\n=== Список квартир ===");
        service.getAllApartments().forEach(System.out::println);
    }

    private void searchApartmentsByPrice() {
        System.out.print("Максимальная цена (руб/мес): ");
        double maxPrice = scanner.nextDouble();
        System.out.println("\n=== Квартиры с ценой до " + maxPrice + " руб/мес ===");
        service.findApartmentsByPrice(maxPrice).forEach(System.out::println);
    }

    private void addTenant() {
        System.out.print("ID арендатора: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("ФИО: ");
        String fullName = scanner.nextLine();
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        System.out.print("Паспорт: ");
        String passport = scanner.nextLine();

        Tenant tenant = new Tenant(id, fullName, phone, passport);
        service.addTenant(tenant);
        System.out.println("Арендатор добавлен: " + tenant);
    }

    private void listTenants() {
        System.out.println("\n=== Список арендаторов ===");
        service.getAllTenants().forEach(System.out::println);
    }

    private void filterTenantsByContract() {
        System.out.print("Дата (до которой искать договоры, формат yyyy-MM-dd): ");
        String dateStr = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateStr, dateFormatter);
        System.out.println("\n=== Арендаторы с договорами до " + date + " ===");
        service.filterTenantsByContractDate(date).forEach(System.out::println);
    }

    private void addContract() {
        System.out.print("ID договора: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("ID квартиры: ");
        int aptId = scanner.nextInt();
        System.out.print("ID арендатора: ");
        int tenantId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Дата начала (yyyy-MM-dd): ");
        LocalDate startDate = LocalDate.parse(scanner.nextLine(), dateFormatter);
        System.out.print("Дата окончания (yyyy-MM-dd): ");
        LocalDate endDate = LocalDate.parse(scanner.nextLine(), dateFormatter);
        System.out.print("Месячная плата: ");
        double rent = scanner.nextDouble();

        Apartment apt = service.getAllApartments().stream()
                .filter(a -> a.getId() == aptId)
                .findFirst()
                .orElse(null);
        Tenant tenant = service.getAllTenants().stream()
                .filter(t -> t.getId() == tenantId)
                .findFirst()
                .orElse(null);

        if (apt != null && tenant != null) {
            Contract contract = new Contract(id, apt, tenant, startDate, endDate, rent);
            service.addContract(contract);
            System.out.println("Договор создан: " + contract);
        } else {
            System.out.println("Ошибка: квартира или арендатор не найдены.");
        }
    }

    private void listContracts() {
        System.out.println("\n=== Список договоров ===");
        service.getAllContracts().forEach(System.out::println);
    }
}

