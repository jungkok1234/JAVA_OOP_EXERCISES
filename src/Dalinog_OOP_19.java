import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Simple booking demo: search flights/hotels, book and cancel reservations.
 */
public class Dalinog_OOP_19 {
    public static void main(String[] args) {
        BookingSystem sys = new BookingSystem();
        sys.seedSampleData();

        System.out.println("Search flights MNL -> CEB:");
        sys.searchFlights("MNL", "CEB").forEach(System.out::println);

        System.out.println("\nSearch hotels in Cebu:");
        sys.searchHotels("Cebu").forEach(System.out::println);

        String r1 = sys.bookFlight("F100", "Alice");
        System.out.println("\nBooked flight reservation id: " + r1);

        String r2 = sys.bookHotel("H10", "Bob", 2);
        System.out.println("Booked hotel reservation id: " + r2);

        System.out.println("\nAll reservations:");
        sys.listReservations().forEach(System.out::println);

        System.out.println("\nCancel reservation " + r1 + ": " + sys.cancelReservation(r1));

        System.out.println("\nReservations after cancellation:");
        sys.listReservations().forEach(System.out::println);
    }
}

class Flight {
    final String id;
    final String origin;
    final String destination;
    final LocalDateTime departure;
    int seatsAvailable;
    final double price;

    Flight(String id, String origin, String destination, LocalDateTime departure, int seatsAvailable, double price) {
        this.id = Objects.requireNonNull(id);
        this.origin = origin;
        this.destination = destination;
        this.departure = departure;
        this.seatsAvailable = Math.max(0, seatsAvailable);
        this.price = price;
    }

    boolean bookSeat() {
        if (seatsAvailable <= 0) return false;
        seatsAvailable--;
        return true;
    }

    void cancelSeat() {
        seatsAvailable++;
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Flight[%s] %s->%s dep:%s seats:%d price:%.2f",
                id, origin, destination, departure.format(f), seatsAvailable, price);
    }
}

class Hotel {
    final String id;
    final String name;
    final String location;
    int roomsAvailable;
    final double pricePerNight;

    Hotel(String id, String name, String location, int roomsAvailable, double pricePerNight) {
        this.id = Objects.requireNonNull(id);
        this.name = name;
        this.location = location;
        this.roomsAvailable = Math.max(0, roomsAvailable);
        this.pricePerNight = pricePerNight;
    }

    boolean bookRoom() {
        if (roomsAvailable <= 0) return false;
        roomsAvailable--;
        return true;
    }

    void cancelRoom() {
        roomsAvailable++;
    }

    @Override
    public String toString() {
        return String.format("Hotel[%s] %s (%s) rooms:%d price/night:%.2f",
                id, name, location, roomsAvailable, pricePerNight);
    }
}

class Reservation {
    final String id;
    final String type; // "FLIGHT" or "HOTEL"
    final String itemId;
    final String customerName;
    final int nights; // for hotels (1 for flight bookings)
    final LocalDateTime created;
    boolean cancelled;

    Reservation(String id, String type, String itemId, String customerName, int nights) {
        this.id = id;
        this.type = type;
        this.itemId = itemId;
        this.customerName = customerName;
        this.nights = nights;
        this.created = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("Reservation[%s] %s -> %s (%s) nights:%d cancelled:%b",
                id, type, itemId, customerName, nights, cancelled);
    }
}

class BookingSystem {
    private final List<Flight> flights = new ArrayList<>();
    private final List<Hotel> hotels = new ArrayList<>();
    private final Map<String, Reservation> reservations = new LinkedHashMap<>();
    private int resCounter = 1;

    // Seed some sample data used in demo
    void seedSampleData() {
        flights.add(new Flight("F100", "MNL", "CEB", LocalDateTime.now().plusHours(3), 5, 1500.0));
        flights.add(new Flight("F200", "MNL", "KLO", LocalDateTime.now().plusDays(1), 2, 3500.0));
        hotels.add(new Hotel("H10", "Cebu Grand", "Cebu", 3, 3000.0));
        hotels.add(new Hotel("H20", "Manila Inn", "MNL", 5, 2500.0));
    }

    // Search methods
    List<Flight> searchFlights(String origin, String destination) {
        String o = origin == null ? "" : origin.toLowerCase();
        String d = destination == null ? "" : destination.toLowerCase();
        List<Flight> out = new ArrayList<>();
        for (Flight f : flights) {
            if (f.origin.toLowerCase().contains(o) && f.destination.toLowerCase().contains(d)) out.add(f);
        }
        return out;
    }

    List<Hotel> searchHotels(String location) {
        String loc = location == null ? "" : location.toLowerCase();
        List<Hotel> out = new ArrayList<>();
        for (Hotel h : hotels) if (h.location.toLowerCase().contains(loc)) out.add(h);
        return out;
    }

    // Booking methods return reservation id or null on failure
    String bookFlight(String flightId, String customerName) {
        Flight f = findFlight(flightId);
        if (f == null) return null;
        if (!f.bookSeat()) return null;
        String rid = nextResId();
        reservations.put(rid, new Reservation(rid, "FLIGHT", flightId, customerName, 1));
        return rid;
    }

    String bookHotel(String hotelId, String customerName, int nights) {
        Hotel h = findHotel(hotelId);
        if (h == null) return null;
        if (!h.bookRoom()) return null;
        String rid = nextResId();
        reservations.put(rid, new Reservation(rid, "HOTEL", hotelId, customerName, Math.max(1, nights)));
        return rid;
    }

    boolean cancelReservation(String reservationId) {
        Reservation r = reservations.get(reservationId);
        if (r == null || r.cancelled) return false;
        if ("FLIGHT".equals(r.type)) {
            Flight f = findFlight(r.itemId);
            if (f != null) f.cancelSeat();
        } else if ("HOTEL".equals(r.type)) {
            Hotel h = findHotel(r.itemId);
            if (h != null) h.cancelRoom();
        }
        r.cancelled = true;
        return true;
    }

    List<Reservation> listReservations() {
        return new ArrayList<>(reservations.values());
    }

    // Helpers
    private Flight findFlight(String id) {
        if (id == null) return null;
        for (Flight f : flights) if (id.equals(f.id)) return f;
        return null;
    }

    private Hotel findHotel(String id) {
        if (id == null) return null;
        for (Hotel h : hotels) if (id.equals(h.id)) return h;
        return null;
    }

    private String nextResId() {
        return "R" + (resCounter++);
    }
}
