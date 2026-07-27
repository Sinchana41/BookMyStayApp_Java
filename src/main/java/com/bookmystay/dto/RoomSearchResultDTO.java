package com.bookmystay.dto;

import com.bookmystay.model.RoomType;
import java.util.List;

public class RoomSearchResultDTO {
    private final RoomType roomType;
    private final int availableCount;
    private final double pricePerNight;
    private final List<String> amenities;

    public RoomSearchResultDTO(RoomType roomType, int availableCount, double pricePerNight, List<String> amenities) {
        this.roomType = roomType;
        this.availableCount = availableCount;
        this.pricePerNight = pricePerNight;
        this.amenities = amenities;
    }

    public RoomType getRoomType() { return roomType; }
    public int getAvailableCount() { return availableCount; }
    public double getPricePerNight() { return pricePerNight; }
    public List<String> getAmenities() { return amenities; }

    @Override
    public String toString() {
        return String.format("Type: %-8s | Available: %-2d | Price/Night: $%.2f | Amenities: %s",
                roomType, availableCount, pricePerNight, amenities);
    }
}