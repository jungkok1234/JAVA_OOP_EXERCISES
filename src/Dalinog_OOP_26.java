import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Dalinog_OOP_26 {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        Seminar s = new Seminar("Java Best Practices",
                LocalDateTime.of(2025, 11, 10, 9, 0),
                LocalDateTime.of(2025, 11, 10, 12, 0),
                "Auditorium A", 3);
        s.addSpeaker("Dr. Santos");
        s.addSpeaker("Eng. Reyes");
        s.displayDetails();

        MusicalPerformance m = new MusicalPerformance("Evening Jazz",
                LocalDateTime.of(2025, 11, 10, 11, 0),
                LocalDateTime.of(2025, 11, 10, 13, 0),
                "Auditorium A");
        m.addPerformer("Trio Blue");
        m.displayDetails();

        System.out.println();
        System.out.println("Conflict? " + (s.conflictsWith(m) ? "Yes" : "No"));

        // schedule list conflict check
        List<Event> events = new ArrayList<>();
        events.add(s);
        events.add(m);
        System.out.println("\nPairwise conflicts:");
        for (int i = 0; i < events.size(); i++) {
            for (int j = i + 1; j < events.size(); j++) {
                System.out.printf(" - %s <-> %s: %s%n",
                        events.get(i).getName(), events.get(j).getName(),
                        events.get(i).conflictsWith(events.get(j)) ? "CONFLICT" : "ok");
            }
        }
    }
}

abstract class Event {
    private final String name;
    private LocalDateTime start;
    private LocalDateTime end;
    private String location;
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Event(String name, LocalDateTime start, LocalDateTime end, String location) {
        this.name = name == null ? "" : name;
        this.start = start;
        this.end = end;
        this.location = location == null ? "" : location;
        if (this.end != null && this.start != null && this.end.isBefore(this.start)) {
            // normalize: ensure end is after start
            LocalDateTime tmp = this.start;
            this.start = this.end;
            this.end = tmp;
        }
    }

    public String getName() { return name; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }
    public String getLocation() { return location; }

    public void setStart(LocalDateTime start) { this.start = start; }
    public void setEnd(LocalDateTime end) { this.end = end; }
    public void setLocation(String location) { this.location = location; }

    public boolean conflictsWith(Event other) {
        if (other == null) return false;
        // conflict if same location AND time intervals overlap
        boolean sameLocation = this.location != null && other.location != null
                && !this.location.isBlank() && this.location.equalsIgnoreCase(other.location);
        if (!sameLocation) return false;
        if (this.start == null || this.end == null || other.start == null || other.end == null) return false;
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
    }

    public void displayDetails() {
        System.out.printf("%s | %s - %s | Location: %s%n",
                name,
                start == null ? "N/A" : start.format(DF),
                end == null ? "N/A" : end.format(DF),
                location);
    }

    @Override
    public String toString() {
        return String.format("%s (%s to %s) @ %s",
                name,
                start == null ? "N/A" : start.format(DF),
                end == null ? "N/A" : end.format(DF),
                location);
    }
}

class Seminar extends Event {
    private final List<String> speakers = new ArrayList<>();
    private int numberOfSpeakersDeclared;

    public Seminar(String name, LocalDateTime start, LocalDateTime end, String location, int declaredSpeakers) {
        super(name, start, end, location);
        this.numberOfSpeakersDeclared = Math.max(0, declaredSpeakers);
    }

    public boolean addSpeaker(String speaker) {
        if (speaker == null || speaker.isBlank()) return false;
        if (speakers.contains(speaker)) return false;
        speakers.add(speaker);
        return true;
    }

    public boolean removeSpeaker(String speaker) { return speakers.remove(speaker); }

    public List<String> getSpeakers() { return List.copyOf(speakers); }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Type: Seminar | Declared speakers: %d | Actual speakers: %s%n",
                numberOfSpeakersDeclared, speakers);
    }
}

class MusicalPerformance extends Event {
    private final List<String> performers = new ArrayList<>();
    private String genre;

    public MusicalPerformance(String name, LocalDateTime start, LocalDateTime end, String location) {
        super(name, start, end, location);
        this.genre = "";
    }

    public void setGenre(String genre) { this.genre = genre == null ? "" : genre; }
    public String getGenre() { return genre; }

    public boolean addPerformer(String p) {
        if (p == null || p.isBlank()) return false;
        if (performers.contains(p)) return false;
        performers.add(p);
        return true;
    }

    public boolean removePerformer(String p) { return performers.remove(p); }

    public List<String> getPerformers() { return List.copyOf(performers); }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Type: MusicalPerformance | Genre: %s | Performers: %s%n", genre.isBlank() ? "N/A" : genre, performers);
    }
}
