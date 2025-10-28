import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Dalinog_OOP_27 {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        CustomerOrder ord = new CustomerOrder("O1001", "Alice", LocalDateTime.now());
        System.out.println(ord);

        OnlineOrder onl = new OnlineOrder("O1002", "Bob", LocalDateTime.now(), 
                "123 Green St, NearbyTown", null);
        System.out.println(onl);
        System.out.println("Estimated delivery: " + onl.getEstimatedDelivery().format(fmt));
        System.out.println("Current tracking status: " + onl.getTrackingStatus());

        
        onl.updateTrackingStatus(OnlineOrder.TrackingStatus.SHIPPED);
        onl.updateTrackingStatus(OnlineOrder.TrackingStatus.IN_TRANSIT);
        onl.updateTrackingStatus(OnlineOrder.TrackingStatus.OUT_FOR_DELIVERY);
        onl.updateTrackingStatus(OnlineOrder.TrackingStatus.DELIVERED);

        System.out.println("\nTracking history:");
        onl.getTrackingHistory().forEach(h -> 
            System.out.println(" - " + h.timestamp.format(fmt) + " : " + h.status)
        );

    
        onl.setTrackingNumber("TRACK-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
        System.out.println("\nUpdated tracking number: " + onl.getTrackingNumber());
    }
}

class CustomerOrder {
    private final String orderId;
    private final String customer;
    private final LocalDateTime orderDate;

    public CustomerOrder(String orderId, String customer, LocalDateTime orderDate) {
        this.orderId = orderId == null ? UUID.randomUUID().toString() : orderId;
        this.customer = customer == null ? "" : customer;
        this.orderDate = orderDate == null ? LocalDateTime.now() : orderDate;
    }

    public String getOrderId() { return orderId; }
    public String getCustomer() { return customer; }
    public LocalDateTime getOrderDate() { return orderDate; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Order[%s] Customer: %s | Date: %s", orderId, customer, orderDate.format(fmt));
    }
}

class OnlineOrder extends CustomerOrder {
    enum TrackingStatus { PENDING, SHIPPED, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, CANCELLED }

    static class StatusRecord {
        final TrackingStatus status;
        final LocalDateTime timestamp;
        StatusRecord(TrackingStatus status, LocalDateTime timestamp) { this.status = status; this.timestamp = timestamp; }
    }

    private String deliveryAddress;
    private String trackingNumber;
    private TrackingStatus trackingStatus = TrackingStatus.PENDING;
    private final List<StatusRecord> trackingHistory = new ArrayList<>();
    private LocalDateTime shippedAt = null;

    public OnlineOrder(String orderId, String customer, LocalDateTime orderDate, String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress == null ? "" : deliveryAddress;
        this.trackingNumber = (trackingNumber == null || trackingNumber.isBlank()) 
                ? generateTrackingNumber() : trackingNumber;
        recordStatus(trackingStatus);
    }

    private String generateTrackingNumber() {
        return "TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress == null ? "" : deliveryAddress; }

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { 
        if (trackingNumber != null && !trackingNumber.isBlank()) this.trackingNumber = trackingNumber; 
    }

    public TrackingStatus getTrackingStatus() { return trackingStatus; }
    public List<StatusRecord> getTrackingHistory() { return List.copyOf(trackingHistory); }

    private void recordStatus(TrackingStatus s) {
        trackingHistory.add(new StatusRecord(s, LocalDateTime.now()));
    }

    public boolean updateTrackingStatus(TrackingStatus newStatus) {
        if (newStatus == null) return false;
        
        if (trackingStatus == TrackingStatus.CANCELLED || trackingStatus == TrackingStatus.DELIVERED) {
            return false;
        }
        this.trackingStatus = newStatus;
        recordStatus(newStatus);
        if (newStatus == TrackingStatus.SHIPPED) shippedAt = LocalDateTime.now();
        return true;
    }

    
    public LocalDateTime getEstimatedDelivery() {
        long days = estimateDeliveryDaysFromAddress();
        
        return getOrderDate().plusDays(days).withHour(18).withMinute(0).withSecond(0).withNano(0);
    }

    private long estimateDeliveryDaysFromAddress() {
        String addr = deliveryAddress.toLowerCase();
        if (addr.contains("express")) return 1;
        int len = deliveryAddress.length();
        if (len < 30) return 2;     
        if (len < 60) return 4;     
        return 7;                    
    }

    public Duration getEstimatedTimeUntilDelivery() {
        LocalDateTime est = getEstimatedDelivery();
        return Duration.between(LocalDateTime.now(), est);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("%s | Delivery: %s | Tracking: %s (%s)", 
                super.toString(), deliveryAddress, trackingNumber, trackingStatus + " @ " + trackingHistory.get(trackingHistory.size()-1).timestamp.format(fmt));
    }
}
