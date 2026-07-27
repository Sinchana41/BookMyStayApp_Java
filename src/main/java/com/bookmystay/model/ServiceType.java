package com.bookmystay.model;

public enum ServiceType {
    BREAKFAST(25.0, "Buffet Breakfast"),
    AIRPORT_PICKUP(50.0, "Private Airport Transfer"),
    SPA_PACKAGE(120.0, "Full Body Spa Session"),
    LATE_CHECKOUT(30.0, "Extended Checkout until 3 PM");

    private final double cost;
    private final String description;

    ServiceType(double cost, String description) {
        this.cost = cost;
        this.description = description;
    }

    public double getCost() { return cost; }
    public String getDescription() { return description; }
}