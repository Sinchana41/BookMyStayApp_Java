import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;
import com.bookmystay.service.BookingQueueService;
import com.bookmystay.service.RoomAllocationService;
import com.bookmystay.service.RoomInventoryService;
import com.bookmystay.service.RoomSearchService;

import java.util.List;
import java.util.Map;

public class BookMyStayApp {
    public static void main(String[] args) {
        // 1. Setup Inventory (2 Suites available)
        RoomInventoryService inventoryService = new RoomInventoryService();
        inventoryService.addOrUpdateRoomType(RoomType.SUITE, 2, 350.0, List.of("WiFi", "Jacuzzi"));

        RoomAllocationService allocationService = new RoomAllocationService(inventoryService);

        // 2. Create Reservations
        Reservation res1 = new Reservation("Alice", RoomType.SUITE, 1);
        Reservation res2 = new Reservation("Bob", RoomType.SUITE, 1);
        Reservation res3 = new Reservation("Charlie", RoomType.SUITE, 1); // Extra request

        System.out.println("--- ALLOCATING PHYSICAL ROOMS ---");

        // Alice gets SUITE-301
        allocationService.allocateRoom(res1);

        // Bob gets SUITE-302
        allocationService.allocateRoom(res2);

        // Charlie tries to allocate, but fails (0 Suites left)
        allocationService.allocateRoom(res3);

        // 3. Display physical room layout snapshot
        allocationService.displayAllocations();
    }
}
