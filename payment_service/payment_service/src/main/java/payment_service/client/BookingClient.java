package payment_service.client;

import booking_service.booking_service.entity.BookingConfirmation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "booking_service", url = "http://localhost:8085/api/v1/booking")
public interface BookingClient {
    @GetMapping("/getBookingById")
    public BookingConfirmation getBookingById(@RequestParam long bookingId);


    @PutMapping("/update_booking")
    public String updateBookingStatus(@RequestParam long bookingId);
}
