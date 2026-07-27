package com.bookmystay.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {

    public enum Status {
        CONFIRMED,
        CANCELLED,
        COMPLETED
    }

    private final String bookingId;
    private final String guestName;
    private final RoomType roomType;
    private final int requestedQuantity;
    private final double totalRoomCost;
    private final LocalDateTime timestamp;
    private Status status;

    public Reservation(String guestName, RoomType roomType, int requestedQuantity, double totalRoomCost) {
        this.bookingId = UUID.randomUUID().toString().substring(0, 8);
        this.guestName = guestName;
        this.roomType = roomType;
        this.requestedQuantity = requestedQuantity;
        this.totalRoomCost = totalRoomCost;
        this.timestamp = LocalDateTime.now();
        this.status = Status.CONFIRMED;
    }

    public String getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public RoomType getRoomType() { return roomType; }
    public int getRequestedQuantity() { return requestedQuantity; }
    public double getTotalRoomCost() { return totalRoomCost; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[ID: %s] Guest: %-10s | Type: %-6s | Qty: %d | Cost: $%.2f | Status: %-9s | Time: %s",
                bookingId, guestName, roomType, requestedQuantity, totalRoomCost, status, timestamp.toLocalTime());
    }
}