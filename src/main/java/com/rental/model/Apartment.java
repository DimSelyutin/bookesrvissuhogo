package com.rental.model;

/**
 * Класс Квартира
 * Представляет информацию о квартире, доступной для аренды
 */
public class Apartment {
    private int id;
    private String address;
    private double price;
    private int rooms;
    private double area;
    private boolean available;

    public Apartment(int id, String address, double price, int rooms, double area) {
        this.id = id;
        this.address = address;
        this.price = price;
        this.rooms = rooms;
        this.area = area;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("Квартира #%d: %s, %.2f руб/мес, %d комн., %.1f кв.м, %s",
                id, address, price, rooms, area, available ? "доступна" : "занята");
    }
}

