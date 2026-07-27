package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;

import java.util.*;

public class RoomAllocationService {

    // HashSet ensures O(1) duplicate prevention for globally assigned room IDs
    private final Set<String> bookedRoomIds = new HashSet<>();

    // RoomType -> Set of assigned room IDs (e.g., SUITE -> ["SUITE-101", "SUITE-102"])
    private final Map<RoomType, Set<String>> assignedRooms = new HashMap<>();

    private final RoomInventoryService inventoryService;

    public RoomAllocationService(RoomInventoryService inventoryService) {
        this.inventoryService = inventoryService;
        for (RoomType type : RoomType.values()) {
            assignedRooms.put(type, new HashSet<>());
        }
    }

    /**
     * Atomically allocates physical room IDs and syncs inventory.
     */
    public synchronized List<String> allocateRoom(Reservation reservation) {
        RoomType roomType = reservation.getRoomType();
        int requestedQty = reservation.getRequestedQuantity();
        int availableCount = inventoryService.getAvailableRooms(roomType);

        // 1. Guard check for inventory
        if (availableCount < requestedQty) {
            System.out.println("❌ ALLOCATION FAILED: Insufficient inventory for " + reservation.getGuestName());
            return Collections.emptyList();
        }

        List<String> newlyAllocatedRooms = new ArrayList<>();

        // 2. Generate and assign unique physical room numbers
        for (int i = 1; i <= requestedQty; i++) {
            String candidateRoomId = generateRoomId(roomType, i);

            // Fast O(1) lookup to ensure no duplicate assignment
            while (bookedRoomIds.contains(candidateRoomId)) {
                candidateRoomId = generateRoomId(roomType, ++i);
            }

            bookedRoomIds.add(candidateRoomId);
            assignedRooms.get(roomType).add(candidateRoomId);
            newlyAllocatedRooms.add(candidateRoomId);
        }

        // 3. Atomically update inventory count
        int remaining = availableCount - requestedQty;
        var details = inventoryService.getRoomDetails(roomType);
        inventoryService.addOrUpdateRoomType(
                roomType,
                remaining,
                details.getPricePerNight(),
                details.getAmenities()
        );

        System.out.println("✅ ROOMS ALLOCATED to " + reservation.getGuestName() +
                ": " + newlyAllocatedRooms + " | Remaining " + roomType + ": " + remaining);

        return newlyAllocatedRooms;
    }

    /**
     * Helper to generate standardized room IDs (e.g., SINGLE-101, SUITE-101).
     */
    private String generateRoomId(RoomType type, int index) {
        int baseNumber = switch (type) {
            case SINGLE -> 100;
            case DOUBLE -> 200;
            case SUITE -> 300;
        };
        return type.name() + "-" + (baseNumber + index);
    }

    /**
     * Displays current allocated physical rooms.
     */
    public void displayAllocations() {
        System.out.println("\n========== CURRENT ROOM ALLOCATIONS ==========");
        assignedRooms.forEach((type, rooms) -> {
            System.out.println(type + " Assigned Rooms: " + (rooms.isEmpty() ? "None" : rooms));
        });
        System.out.println("Total Occupied Rooms Globally: " + bookedRoomIds.size());
        System.out.println("=============================================\n");
    }
}