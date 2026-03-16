package payment_service.controller;

import booking_service.booking_service.entity.BookingConfirmation;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.stripe.model.checkout.Session;
import org.springframework.web.bind.annotation.*;
import payment_service.client.BookingClient;
import payment_service.dto.ProductRequest;
import payment_service.dto.StripeResponse;
import payment_service.service.StripeService;

@RestController
@RequestMapping("/product/v1")
public class ProductCheckoutController {

    private BookingClient bookingClient;
    private StripeService stripeService;

    public ProductCheckoutController(BookingClient bookingClient, StripeService stripeService) {
        this.bookingClient = bookingClient;
        this.stripeService = stripeService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkoutProducts(//@RequestBody ProductRequest productRequest
                                                           @RequestParam long bookingId) {
        BookingConfirmation bookingDetails = bookingClient.getBookingById(bookingId);
        ProductRequest productRequest = new ProductRequest();
        productRequest.setName(bookingDetails.getClinicName());
        productRequest.setAmount(bookingDetails.getAmount());
        productRequest.setCurrency("USD");
        productRequest.setQuantity(1L);
        productRequest.setBookingId(bookingId);

        StripeResponse stripeResponse = stripeService.checkoutProducts(productRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stripeResponse);
    }

    @GetMapping("/success")
    public ResponseEntity<String> handleSuccess(@RequestParam("session_id") String sessionId,
                                                @RequestParam("bookingId") String bookingId
    ) {
        Stripe.apiKey = "sk_test_51TBYWO2KZTKRhWlmQcGrxAz1EPxhj5vwDDnOMMdYwWzb0ekIbSOlqxZnhaRtPJvBK12u6koOhXGGPQFZfU5o36DD00WrNVvbBq";

        try {
            Session session = Session.retrieve(sessionId);
            String paymentStatus = session.getPaymentStatus();

            if ("paid".equalsIgnoreCase(paymentStatus)) {
                //Update Booking Details
                System.out.println("✅ Payment successful: true");
                bookingClient.updateBookingStatus(Long.parseLong(bookingId));
                return ResponseEntity.ok("Payment successful");
            } else {
                System.out.println("❌ Payment not completed: false");
                return ResponseEntity.status(400).body("Payment not completed");
            }

        } catch (StripeException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Stripe error occurred");
        }
    }


    @GetMapping("/cancel")
    public ResponseEntity<String> handleCancel() {
        System.out.println("❌ Payment cancelled: false");
        return ResponseEntity.ok("Payment cancelled");
    }
}