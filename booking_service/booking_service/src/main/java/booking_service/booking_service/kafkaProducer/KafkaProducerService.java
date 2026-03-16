package booking_service.booking_service.kafkaProducer;

import booking_service.booking_service.Dto.BookingEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String TOPIC = "booking-topic";

    @Autowired
    private KafkaTemplate<String, BookingEvent> kafkaTemplate;

    public void sendBookingEvent(BookingEvent event) {

        kafkaTemplate.send(TOPIC, event);

        System.out.println("Booking event sent to Kafka: " + event.getBookingId());
    }

}
