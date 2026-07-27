import com.bookmystay.model.RoomType;
import com.bookmystay.service.RoomInventoryService;

import java.util.List;

public class BookMyStayApp {
    public static void main(String[] args) {
        RoomInventoryService inventoryService = new RoomInventoryService();

        // 1. Initialize Inventory
        inventoryService.addOrUpdateRoomType(RoomType.SINGLE, 10, 100.0, List.of("WiFi", "TV"));
        inventoryService.addOrUpdateRoomType(RoomType.DOUBLE, 5, 180.0, List.of("WiFi", "TV", "Mini-bar"));
        inventoryService.addOrUpdateRoomType(RoomType.SUITE, 2, 350.0, List.of("WiFi", "TV", "Mini-bar", "Jacuzzi", "Ocean View"));

        // 2. Display Real-Time Snapshot
        inventoryService.displayInventory();

        // 3. Dynamic Update (Admin adds 3 more Suites)
        inventoryService.addOrUpdateRoomType(RoomType.SUITE, 5, 350.0, List.of("WiFi", "TV", "Mini-bar", "Jacuzzi", "Ocean View"));

        // 4. Verify O(1) Availability Lookup
        System.out.println("Updated Suite Count: " + inventoryService.getAvailableRooms(RoomType.SUITE));
    }
}
