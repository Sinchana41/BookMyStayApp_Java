package com.bookmystay.model;

import java.util.List;

public class RoomTypeDetails {

    private double pricePerNight;
    private List<String> amenities;

    public RoomTypeDetails(double pricePerNight, List<String> amenities) {
        this.pricePerNight = pricePerNight;
        this.amenities = amenities;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public List<String> getAmenities() {
        return amenities;
    }
}
