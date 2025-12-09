package com.rental.model;

import java.time.LocalDate;

/**
 * Класс Договор
 * Представляет договор аренды между арендатором и квартирой
 */
public class Contract {
    private int id;
    private Apartment apartment;
    private Tenant tenant;
    private LocalDate startDate;
    private LocalDate endDate;
    private double monthlyRent;

    public Contract(int id, Apartment apartment, Tenant tenant, LocalDate startDate, LocalDate endDate, double monthlyRent) {
        this.id = id;
        this.apartment = apartment;
        this.tenant = tenant;
        this.startDate = startDate;
        this.endDate = endDate;
        this.monthlyRent = monthlyRent;
        
        // Устанавливаем дату окончания договора для арендатора
        tenant.setContractEndDate(endDate);
        // Помечаем квартиру как занятую
        apartment.setAvailable(false);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Apartment getApartment() {
        return apartment;
    }

    public void setApartment(Apartment apartment) {
        this.apartment = apartment;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
        tenant.setContractEndDate(endDate);
    }

    public double getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    @Override
    public String toString() {
        return String.format("Договор #%d: Квартира #%d - Арендатор #%d, с %s по %s, %.2f руб/мес",
                id, apartment.getId(), tenant.getId(), startDate, endDate, monthlyRent);
    }
}

