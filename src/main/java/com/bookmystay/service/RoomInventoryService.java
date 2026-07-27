package com.bookmystay.service;

import com.bookmystay.model.RoomType;
import com.bookmystay.model.RoomTypeDetails;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomInventoryService {

    // HashMap<String, Integer> -> Room type -> available count
    private final Map<RoomType, Integer> roomCounts = new HashMap<>();

    // HashMap<String, Double> / Details -> Room type -> price and metadata
    private final Map<RoomType, RoomTypeDetails> roomDetails = new HashMap<>();

    /**
     * Initializes or updates a room type in the central inventory.
     */
    public synchronized void addOrUpdateRoomType(RoomType roomType, int count, double pricePerNight, List<String> amenities) {
        if (count < 0 || pricePerNight < 0) {
            throw new IllegalArgumentException("Count and price must be non-negative.");
        }

        roomCounts.put(roomType, count);
        roomDetails.put(roomType, new RoomTypeDetails(pricePerNight, amenities));

        System.out.println("[INVENTORY LOG] Updated " + roomType + " | Count: " + count + " | Price: $" + pricePerNight);
    }

    /**
     * Real-time O(1) inventory count check.
     */
    public int getAvailableRooms(RoomType roomType) {
        return roomCounts.getOrDefault(roomType, 0);
    }

    /**
     * O(1) price lookup.
     */
    public double getRoomPrice(RoomType roomType) {
        RoomTypeDetails details = roomDetails.get(roomType);
        if (details == null) {
            throw new IllegalArgumentException("Room type " + roomType + " not configured.");
        }
        return details.getPricePerNight();
    }
    /**
     * O(1) lookup to get room details (price and amenities).
     */
    public RoomTypeDetails getRoomDetails(RoomType roomType) {
        return roomDetails.get(roomType);
    }

    /**
     * Displays a full real-time snapshot of the room inventory.
     */
    public void displayInventory() {
        System.out.println("\n========== REAL-TIME ROOM INVENTORY ==========");
        for (RoomType type : roomCounts.keySet()) {
            int count = roomCounts.get(type);
            RoomTypeDetails details = roomDetails.get(type);
            System.out.printf("Type: %-8s | Available: %-3d | Price: $%.2f | Amenities: %s%n",
                    type, count, details.getPricePerNight(), details.getAmenities());
        }
        System.out.println("=============================================\n");
    }
}