import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Dalinog_OOP_12 {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        Airplane f1 = new Airplane("PR123", "Manila", LocalDateTime.now().plusHours(2));
        Airplane f2 = new Airplane("GA456", "Cebu", LocalDateTime.now().minusMinutes(15));

        System.out.println(f1);
        System.out.println("Status: " + f1.status());
        System.out.println("Minutes until departure: " + f1.minutesUntilDeparture());

        System.out.println();

        System.out.println(f2);
        System.out.println("Status: " + f2.status());
        System.out.println("Minutes until departure: " + f2.minutesUntilDeparture());

        System.out.println("\nDelaying flight " + f1.getFlightNumber() + " by 45 minutes...");
        f1.delayByMinutes(45);
        System.out.println(f1);
        System.out.println("Status: " + f1.status());
        System.out.println("New departure: " + f1.getEffectiveDeparture().format(fmt));
    }
}

class Airplane {
    private final String flightNumber;
    private String destination;
    private LocalDateTime departure;     // scheduled departure
    private int delayMinutes = 0;        // accumulated delay in minutes
    private boolean cancelled = false;

    public Airplane(String flightNumber, String destination, LocalDateTime departure) {
        if (flightNumber == null || flightNumber.isBlank())
            throw new IllegalArgumentException("flightNumber required");
        this.flightNumber = flightNumber;
        this.destination = destination == null ? "" : destination;
        this.departure = departure == null ? LocalDateTime.now() : departure;
    }

    // Accessors
    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }
    public LocalDateTime getDeparture() { return departure; }
    public int getDelayMinutes() { return delayMinutes; }
    public boolean isCancelled() { return cancelled; }

    // Mutators
    public void setDestination(String destination) { this.destination = destination == null ? "" : destination; }
    public void setDeparture(LocalDateTime departure) { this.departure = departure == null ? LocalDateTime.now() : departure; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }

    // Delay operations
    public void delayByMinutes(int minutes) {
        if (minutes <= 0) return;
        this.delayMinutes += minutes;
    }

    public void setDelayMinutes(int minutes) {
        this.delayMinutes = Math.max(0, minutes);
    }

    // Effective departure time considering delays
    public LocalDateTime getEffectiveDeparture() {
        return departure.plusMinutes(delayMinutes);
    }

    // Minutes until (effective) departure; negative if already departed
    public long minutesUntilDeparture() {
        Duration d = Duration.between(LocalDateTime.now(), getEffectiveDeparture());
        return d.toMinutes();
    }

    // Check flight status
    public String status() {
        if (cancelled) return "Cancelled";
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime eff = getEffectiveDeparture();

        if (now.isBefore(eff.minusMinutes(30))) {
            return isDelayed() ? "Delayed (scheduled)" : "Scheduled";
        } else if (now.isBefore(eff)) {
            return isDelayed() ? "Delayed (boarding soon)" : "Boarding";
        } else {
            return "Departed";
        }
    }

    public boolean isDelayed() {
        return delayMinutes > 0;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Flight %s -> %s | Scheduled: %s | Delay: %d min",
                flightNumber, destination, departure.format(fmt), delayMinutes);
    }
}
