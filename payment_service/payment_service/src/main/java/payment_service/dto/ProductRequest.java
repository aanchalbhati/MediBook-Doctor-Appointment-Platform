package payment_service.dto;

public class ProductRequest {
    private float amount;
    private Long quantity;
    private String name;
    private String currency;
    private long bookingId;

    public long getBookingId() {
        return bookingId;
    }



    public static void setBookingId(long bookingId) {

    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getCurrency(String usd) {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }
}