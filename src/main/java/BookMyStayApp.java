import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;
import com.bookmystay.service.BookingQueueService;
import com.bookmystay.service.RoomInventoryService;
import com.bookmystay.service.RoomSearchService;

import java.util.List;
import java.util.Map;

public class BookMyStayApp {
    public static void main(String[] args) {
        // 1. Setup Inventory (Only 1 Suite available)
        RoomInventoryService inventoryService = new RoomInventoryService();
        inventoryService.addOrUpdateRoomType(RoomType.SINGLE, 5, 100.0, List.of("WiFi", "TV"));
        inventoryService.addOrUpdateRoomType(RoomType.SUITE, 1, 350.0, List.of("WiFi", "Jacuzzi"));

        BookingQueueService queueService = new BookingQueueService(inventoryService);

        System.out.println("\n--- 1. ARRIVING HIGH TRAFFIC REQUESTS (ENQUEUE) ---");
        // Guest A, B, and C all request the SUITE almost simultaneously
        queueService.addBookingRequest(new Reservation("Athish", RoomType.SUITE, 1));
        queueService.addBookingRequest(new Reservation("Arjun", RoomType.SUITE, 1));
        queueService.addBookingRequest(new Reservation("Abhimanyu", RoomType.SINGLE, 2));

        System.out.println("\nPending Requests in Queue: " + queueService.getPendingRequestCount());

        System.out.println("\n--- 2. SEQUENTIAL FIFO PROCESSING ---");
        // Athish arrived first -> Gets the 1 SUITE
        queueService.processNextRequest();

        // Arjun arrived second -> Rejected because Alice took the last SUITE
        queueService.processNextRequest();

        // Abhimanyu requested SINGLE -> Confirmed (5 available)
        queueService.processNextRequest();

        System.out.println("\nPending Requests in Queue: " + queueService.getPendingRequestCount());
    }
}
