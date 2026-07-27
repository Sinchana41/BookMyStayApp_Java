package com.bookmystay.service;

import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.RoomType;
import com.bookmystay.model.RoomTypeDetails;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RoomSearchService {

    private final RoomInventoryService inventoryService;

    // Inject the single source of truth (InventoryService)
    public RoomSearchService(RoomInventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Search and display only available rooms (Read-only lookup).
     */
    public Map<RoomType, RoomSearchResultDTO> searchAvailableRooms() {
        Map<RoomType, RoomSearchResultDTO> availableRooms = new HashMap<>();

        for (RoomType roomType : RoomType.values()) {
            int availableCount = inventoryService.getAvailableRooms(roomType);

            // Defensive check: Filter out zero/unavailable inventory
            if (availableCount > 0) {
                double price = inventoryService.getRoomPrice(roomType);
                RoomTypeDetails details = inventoryService.getRoomDetails(roomType);

                // Return a defensive DTO snapshot
                availableRooms.put(roomType, new RoomSearchResultDTO(
                        roomType,
                        availableCount,
                        price,
                        Collections.unmodifiableList(details.getAmenities()) // Defensive copy of list
                ));
            }
        }
        return availableRooms;
    }

    /**
     * Validates if a specific room type has at least requested quantity available.
     */
    public boolean isRoomAvailable(RoomType roomType, int requiredQuantity) {
        if (requiredQuantity <= 0) {
            return false;
        }
        return inventoryService.getAvailableRooms(roomType) >= requiredQuantity;
    }
}