package com.bookmystay.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final String bookingId;
    private final String guestName;
    private final RoomType roomType;
    private final int requestedQuantity;
    private final LocalDateTime timestamp;

    public Reservation(String guestName, RoomType roomType, int requestedQuantity) {
        this.bookingId = UUID.randomUUID().toString().substring(0, 8);
        this.guestName = guestName;
        this.roomType = roomType;
        this.requestedQuantity = requestedQuantity;
        this.timestamp = LocalDateTime.now();
    }

    public String getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public RoomType getRoomType() { return roomType; }
    public int getRequestedQuantity() { return requestedQuantity; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("[ID: %s] Guest: %-10s | Type: %-6s | Qty: %d | Time: %s",
                bookingId, guestName, roomType, requestedQuantity, timestamp.toLocalTime());
    }
}