package com.bookmystay.model;

public class AddOnService {
    private final ServiceType serviceType;
    private final double cost;

    public AddOnService(ServiceType serviceType) {
        this.serviceType = serviceType;
        this.cost = serviceType.getCost();
    }

    public ServiceType getServiceType() { return serviceType; }
    public double getCost() { return cost; }

    @Override
    public String toString() {
        return String.format("%s ($%.2f)", serviceType.getDescription(), cost);
    }
}