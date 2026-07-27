package com.bookmystay.service;

import com.bookmystay.model.AddOnService;
import com.bookmystay.model.ServiceType;

import java.util.*;

public class AddOnServiceManager {

    // Map<String, List<AddOnService>> -> reservationId -> list of attached services
    private final Map<String, List<AddOnService>> reservationServices = new HashMap<>();

    /**
     * Attaches an add-on service to a specific reservation ID.
     */
    public synchronized void addServiceToReservation(String reservationId, ServiceType serviceType) {
        AddOnService service = new AddOnService(serviceType);

        // Map method computeIfAbsent ensures a List is created if it doesn't exist yet
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println("ADD-ON ATTACHED: " + serviceType + " added to Reservation [" + reservationId + "]");
    }

    /**
     * Retrieves all add-on services associated with a reservation ID.
     */
    public List<AddOnService> getServicesForReservation(String reservationId) {
        return reservationServices.getOrDefault(reservationId, Collections.emptyList());
    }

    /**
     * Calculates total add-on cost for a reservation.
     */
    public double calculateTotalAddOnCost(String reservationId) {
        List<AddOnService> services = getServicesForReservation(reservationId);
        return services.stream()
                .mapToDouble(AddOnService::getCost)
                .sum();
    }

    /**
     * Displays a summary breakdown of services attached to a reservation.
     */
    public void displayServiceBreakdown(String reservationId) {
        List<AddOnService> services = getServicesForReservation(reservationId);
        double totalCost = calculateTotalAddOnCost(reservationId);

        System.out.println("\n--- ADD-ON SERVICE BREAKDOWN [Reservation ID: " + reservationId + "] ---");
        if (services.isEmpty()) {
            System.out.println("No add-on services selected.");
        } else {
            services.forEach(s -> System.out.println(" • " + s));
            System.out.printf("Total Add-On Charges: $%.2f%n", totalCost);
        }
        System.out.println("------------------------------------------------------------------");
    }
}