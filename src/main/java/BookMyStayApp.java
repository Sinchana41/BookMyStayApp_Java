import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.RoomType;
import com.bookmystay.service.RoomInventoryService;
import com.bookmystay.service.RoomSearchService;

import java.util.List;
import java.util.Map;

public class BookMyStayApp {
    public static void main(String[] args) {
        // 1. Setup Inventory
        RoomInventoryService inventoryService = new RoomInventoryService();
        inventoryService.addOrUpdateRoomType(RoomType.SINGLE, 5, 100.0, List.of("WiFi", "TV"));
        inventoryService.addOrUpdateRoomType(RoomType.DOUBLE, 0, 180.0, List.of("WiFi", "TV", "Mini-bar")); // OUT OF STOCK
        inventoryService.addOrUpdateRoomType(RoomType.SUITE, 2, 350.0, List.of("WiFi", "TV", "Jacuzzi"));

        // 2. Guest performs Search
        RoomSearchService searchService = new RoomSearchService(inventoryService);
        System.out.println("\n GUEST SEARCH RESULTS (Only Available Rooms):");

        Map<RoomType, RoomSearchResultDTO> searchResults = searchService.searchAvailableRooms();
        searchResults.values().forEach(System.out::println);

        // 3. Perform specific availability checks
        System.out.println("\nIs DOUBLE room available (1 requested)? " + searchService.isRoomAvailable(RoomType.DOUBLE, 1));
        System.out.println("Is SUITE room available (2 requested)? " + searchService.isRoomAvailable(RoomType.SUITE, 2));
        System.out.println("Is SUITE room available (3 requested)? " + searchService.isRoomAvailable(RoomType.SUITE, 3));
    }
}
