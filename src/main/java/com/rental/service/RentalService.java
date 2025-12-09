package com.rental.service;

import com.rental.model.Apartment;
import com.rental.model.Tenant;
import com.rental.model.Contract;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для обработки данных системы аренды жилья
 */
public class RentalService {
    private List<Apartment> apartments;
    private List<Tenant> tenants;
    private List<Contract> contracts;

    public RentalService() {
        this.apartments = new ArrayList<>();
        this.tenants = new ArrayList<>();
        this.contracts = new ArrayList<>();
    }

    // Методы для работы с квартирами
    public void addApartment(Apartment apartment) {
        apartments.add(apartment);
    }

    public List<Apartment> getAllApartments() {
        return new ArrayList<>(apartments);
    }

    /**
     * Поиск квартир по цене (не превышающей указанную)
     */
    public List<Apartment> findApartmentsByPrice(double maxPrice) {
        return apartments.stream()
                .filter(apt -> apt.getPrice() <= maxPrice && apt.isAvailable())
                .collect(Collectors.toList());
    }

    // Методы для работы с арендаторами
    public void addTenant(Tenant tenant) {
        tenants.add(tenant);
    }

    public List<Tenant> getAllTenants() {
        return new ArrayList<>(tenants);
    }

    /**
     * Фильтрация арендаторов по сроку договора
     * Возвращает арендаторов, у которых договор заканчивается до указанной даты
     */
    public List<Tenant> filterTenantsByContractDate(LocalDate beforeDate) {
        return tenants.stream()
                .filter(tenant -> tenant.getContractEndDate() != null 
                        && tenant.getContractEndDate().isBefore(beforeDate))
                .collect(Collectors.toList());
    }

    // Методы для работы с договорами
    public void addContract(Contract contract) {
        contracts.add(contract);
    }

    public List<Contract> getAllContracts() {
        return new ArrayList<>(contracts);
    }
}

