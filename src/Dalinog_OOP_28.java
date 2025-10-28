import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Dalinog_OOP_28 {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        ResortReservation resort = new ResortReservation(
                UUID.randomUUID().toString(), "Alice Gomez",
                LocalDateTime.of(2025, 12, 20, 15, 0),
                402);
        resort.confirm();
        resort.addRequest("Late check-in");
        resort.changeRoom(505);
        System.out.println(resort);
        System.out.println("Status: " + resort.getStatus());
        System.out.println("Check-in: " + resort.getDate().format(fmt));
        System.out.println();

        RailwayReservation rail = new RailwayReservation(
                UUID.randomUUID().toString(), "Ben Cruz",
                LocalDateTime.of(2025, 12, 20, 9, 30),
                "B2", "12A");
        System.out.println(rail);
        rail.changeSeat("14C");
        rail.cancel();
        System.out.println("After modifications:");
        System.out.println(rail);
        System.out.println("Is cancelled? " + rail.isCancelled());
    }
}

class Reservation {
    enum Status { PENDING, CONFIRMED, CANCELLED }

    private final String reservationId;
    private String customerName;
    private LocalDateTime date;
    private Status status;

    public Reservation(String reservationId, String customerName, LocalDateTime date) {
        this.reservationId = (reservationId == null || reservationId.isBlank())
                ? UUID.randomUUID().toString()
                : reservationId;
        this.customerName = customerName == null ? "" : customerName;
        this.date = date == null ? LocalDateTime.now() : date;
        this.status = Status.PENDING;
    }

    public String getReservationId() { return reservationId; }
    public String getCustomerName() { return customerName; }
    public LocalDateTime getDate() { return date; }
    public Status getStatus() { return status; }

    public boolean setCustomerName(String name) {
        if (name == null || status == Status.CANCELLED) return false;
        this.customerName = name;
        return true;
    }

    public boolean modifyDate(LocalDateTime newDate) {
        if (newDate == null || status == Status.CANCELLED) return false;
        this.date = newDate;
        return true;
    }

    public boolean confirm() {
        if (status == Status.CANCELLED) return false;
        status = Status.CONFIRMED;
        return true;
    }

    public boolean cancel() {
        if (status == Status.CANCELLED) return false;
        status = Status.CANCELLED;
        return true;
    }

    public boolean isCancelled() { return status == Status.CANCELLED; }
    public boolean isConfirmed() { return status == Status.CONFIRMED; }

    @Override
    public String toString() {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Reservation[%s] %s | %s | Status: %s",
                reservationId, customerName, date.format(df), status);
    }

    public String getStatusName() { return status.name(); }
}

class ResortReservation extends Reservation {
    private int roomNumber;
    private String specialRequest;

    public ResortReservation(String reservationId, String customerName, LocalDateTime date, int roomNumber) {
        super(reservationId, customerName, date);
        this.roomNumber = Math.max(0, roomNumber);
        this.specialRequest = "";
    }

    public int getRoomNumber() { return roomNumber; }

    public boolean changeRoom(int newRoom) {
        if (isCancelled() || newRoom <= 0) return false;
        this.roomNumber = newRoom;
        return true;
    }

    public void addRequest(String request) {
        if (request == null || request.isBlank()) return;
        if (specialRequest.isBlank()) specialRequest = request;
        else specialRequest += "; " + request;
    }

    public String getSpecialRequest() { return specialRequest; }

    @Override
    public String toString() {
        return String.format("%s | Room: %d | Requests: %s",
                super.toString(), roomNumber, specialRequest.isBlank() ? "None" : specialRequest);
    }
}

class RailwayReservation extends Reservation {
    private String coach;
    private String seatNumber;

    public RailwayReservation(String reservationId, String customerName, LocalDateTime date, String coach, String seatNumber) {
        super(reservationId, customerName, date);
        this.coach = coach == null ? "" : coach;
        this.seatNumber = seatNumber == null ? "" : seatNumber;
    }

    public String getCoach() { return coach; }
    public String getSeatNumber() { return seatNumber; }

    public boolean changeSeat(String newSeat) {
        if (isCancelled() || newSeat == null || newSeat.isBlank()) return false;
        this.seatNumber = newSeat;
        return true;
    }

    public boolean changeCoach(String newCoach) {
        if (isCancelled() || newCoach == null || newCoach.isBlank()) return false;
        this.coach = newCoach;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s | Coach: %s | Seat: %s",
                super.toString(), coach.isBlank() ? "N/A" : coach, seatNumber.isBlank() ? "N/A" : seatNumber);
    }
}