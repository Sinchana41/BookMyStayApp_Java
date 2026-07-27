import com.bookmystay.dto.RoomSearchResultDTO;
import com.bookmystay.model.Reservation;
import com.bookmystay.model.RoomType;
import com.bookmystay.model.ServiceType;
import com.bookmystay.service.*;

import java.util.List;
import java.util.Map;

public class BookMyStayApp {
    public static void main(String[] args) {
        BookingHistoryService historyService = new BookingHistoryService();

        // 1. Simulate confirming bookings
        Reservation res1 = new Reservation("Arjun", RoomType.SUITE, 1, 350.0);
        Reservation res2 = new Reservation("Aryan", RoomType.DOUBLE, 2, 360.0);
        Reservation res3 = new Reservation("Athesh", RoomType.SINGLE, 1, 100.0);

        historyService.recordReservation(res1);
        historyService.recordReservation(res2);
        historyService.recordReservation(res3);

        // 2. Simulate cancellation by guest (Aryan)
        historyService.cancelReservation(res2.getBookingId());

        // 3. Generate historical audit and management report
        historyService.generateManagementReport();
    }
}
