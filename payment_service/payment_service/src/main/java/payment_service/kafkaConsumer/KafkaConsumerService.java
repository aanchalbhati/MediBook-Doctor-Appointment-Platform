package payment_service.kafkaConsumer;

import booking_service.booking_service.Dto.BookingEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import payment_service.dto.ProductRequest;
import payment_service.dto.StripeResponse;
import payment_service.service.StripeService;

@Service
public class KafkaConsumerService {

    @Autowired
    private StripeService stripeService;

    @KafkaListener(topics = "booking-topic", groupId = "payment-group")
    public void consume(BookingEvent event) {

        System.out.println("Booking received from Kafka: " + event.getBookingId());

        try {

            // Create payment request
            ProductRequest productRequest = new ProductRequest();
            productRequest.setName("Doctor Appointment - " + event.getDoctorName());
            productRequest.setAmount(event.getAmount());
            productRequest.setCurrency("USD");
            productRequest.setQuantity(1L);
            productRequest.setBookingId(event.getBookingId());

            // Call Stripe service
            StripeResponse response = stripeService.checkoutProducts(productRequest);

            System.out.println("Payment session created successfully");
            System.out.println("Session ID: " + response.getSessionId());
            System.out.println("Payment URL: " + response.getSessionUrl());

        } catch (Exception e) {

            System.out.println("Error while processing payment for booking: " + event.getBookingId());
            e.printStackTrace();
        }
    }
}
