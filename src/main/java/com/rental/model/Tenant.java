package com.rental.model;

import java.time.LocalDate;

/**
 * Класс Арендатор
 * Представляет информацию об арендаторе
 */
public class Tenant {
    private int id;
    private String fullName;
    private String phone;
    private String passport;
    private LocalDate contractEndDate;

    public Tenant(int id, String fullName, String phone, String passport) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.passport = passport;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    @Override
    public String toString() {
        return String.format("Арендатор #%d: %s, тел: %s, паспорт: %s, договор до: %s",
                id, fullName, phone, passport,
                contractEndDate != null ? contractEndDate.toString() : "не указан");
    }
}

