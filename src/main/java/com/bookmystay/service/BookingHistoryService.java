package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookingHistoryService {

    // Sequential append-only audit trail
    private final List<Reservation> bookingHistory = new ArrayList<>();

    /**
     * Persists a confirmed reservation into history.
     */
    public synchronized void recordReservation(Reservation reservation) {
        bookingHistory.add(reservation);
        System.out.println("RECORDED IN HISTORY: " + reservation.getBookingId());
    }

    /**
     * Cancels an existing booking in history for audit compliance.
     */
    public synchronized boolean cancelReservation(String bookingId) {
        for (Reservation res : bookingHistory) {
            if (res.getBookingId().equalsIgnoreCase(bookingId) && res.getStatus() == Reservation.Status.CONFIRMED) {
                res.setStatus(Reservation.Status.CANCELLED);
                System.out.println("CANCELLED IN HISTORY: Reservation ID " + bookingId);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves unmodifiable view of all historical reservations.
     */
    public List<Reservation> getAllHistory() {
        return Collections.unmodifiableList(bookingHistory);
    }

    /**
     * Generates an executive inventory and revenue report.
     */
    public void generateManagementReport() {
        System.out.println("\n=======================================================");
        System.out.println("           BOOKMYSTAY EXECUTIVE MANAGEMENT REPORT       ");
        System.out.println("=======================================================");

        if (bookingHistory.isEmpty()) {
            System.out.println("No booking records found in system history.");
            return;
        }

        long totalBookings = bookingHistory.size();
        long confirmedCount = bookingHistory.stream().filter(r -> r.getStatus() == Reservation.Status.CONFIRMED).count();
        long cancelledCount = bookingHistory.stream().filter(r -> r.getStatus() == Reservation.Status.CANCELLED).count();

        double totalRevenue = bookingHistory.stream()
                .filter(r -> r.getStatus() == Reservation.Status.CONFIRMED)
                .mapToDouble(Reservation::getTotalRoomCost)
                .sum();

        System.out.printf("• Total Bookings Processed : %d%n", totalBookings);
        System.out.printf("• Active Confirmed Bookings: %d%n", confirmedCount);
        System.out.printf("• Cancelled Bookings       : %d%n", cancelledCount);
        System.out.printf("• Total Confirmed Revenue  : $%.2f%n", totalRevenue);
        System.out.println("-------------------------------------------------------");
        System.out.println("Detailed Log:");
        bookingHistory.forEach(r -> System.out.println("  " + r));
        System.out.println("=======================================================\n");
    }
}