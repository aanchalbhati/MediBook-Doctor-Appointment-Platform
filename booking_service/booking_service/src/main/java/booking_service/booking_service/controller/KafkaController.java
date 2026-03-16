package booking_service.booking_service.controller;
import booking_service.booking_service.Dto.BookingEvent;
import booking_service.booking_service.kafkaProducer.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/booking")
public class KafkaController {

    @Autowired
    private KafkaProducerService producer;

    @PostMapping("/create")
    public String createBooking(@RequestBody BookingEvent event) {

        producer.sendBookingEvent(event);

        return "Booking event sent to Kafka";
    }
}
