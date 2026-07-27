import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;
import com.bookmystay.model.ServiceType;
import com.bookmystay.service.*;

import java.util.List;
import java.util.Map;

public class BookMyStayApp {
    public static void main(String[] args) {
        // Create sample reservation
        Reservation res = new Reservation("Arjun", RoomType.SUITE, 1);
        String bookingId = res.getBookingId();

        AddOnServiceManager addOnManager = new AddOnServiceManager();

        System.out.println("--- ADDING OPTIONAL SERVICES ---");
        // 1. Attach multiple services to Arjun's booking ID
        addOnManager.addServiceToReservation(bookingId, ServiceType.BREAKFAST);
        addOnManager.addServiceToReservation(bookingId, ServiceType.AIRPORT_PICKUP);
        addOnManager.addServiceToReservation(bookingId, ServiceType.SPA_PACKAGE);

        // 2. View itemized service breakdown and total charges
        addOnManager.displayServiceBreakdown(bookingId);
    }
}
