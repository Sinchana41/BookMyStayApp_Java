package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;

import java.util.LinkedList;
import java.util.Queue;

public class BookingQueueService {

    // Queue<Reservation> using LinkedList implementation
    private final Queue<Reservation> bookingQueue = new LinkedList<>();
    private final RoomInventoryService inventoryService;

    public BookingQueueService(RoomInventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Enqueues an incoming booking request (FIFO order).
     */
    public synchronized void addBookingRequest(Reservation reservation) {
        bookingQueue.offer(reservation);
        System.out.println("ENQUEUED: " + reservation);
    }

    /**
     * Processes the next reservation in FIFO queue order against live inventory.
     */
    public synchronized void processNextRequest() {
        Reservation reservation = bookingQueue.poll(); // Dequeue head of queue

        if (reservation == null) {
            System.out.println("Queue is empty. No bookings to process.");
            return;
        }

        RoomType requestedType = reservation.getRoomType();
        int requestedQty = reservation.getRequestedQuantity();
        int availableCount = inventoryService.getAvailableRooms(requestedType);

        // Atomic check and allocation
        if (availableCount >= requestedQty) {
            int remaining = availableCount - requestedQty;

            // Fetch existing details to update inventory count
            var details = inventoryService.getRoomDetails(requestedType);
            inventoryService.addOrUpdateRoomType(
                    requestedType,
                    remaining,
                    details.getPricePerNight(),
                    details.getAmenities()
            );

            System.out.println("CONFIRMED: " + reservation + " | Remaining " + requestedType + " Count: " + remaining);
        } else {
            System.out.println("REJECTED: " + reservation + " | Reason: Insufficient Inventory (Requested "
                    + requestedQty + ", Available " + availableCount + ")");
        }
    }

    /**
     * Returns current count of pending requests in the queue.
     */
    public int getPendingRequestCount() {
        return bookingQueue.size();
    }
}