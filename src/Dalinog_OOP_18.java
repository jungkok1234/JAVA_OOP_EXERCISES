import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalDouble;

public class Dalinog_OOP_18 {
    public static void main(String[] args) {
        Restaurant r = new Restaurant("Tasty Eats");

        r.addItem("I001", "Burger", 150.00);
        r.addItem("I002", "Pasta", 220.00);
        r.addItem("I003", "Salad", 120.00);

        r.addRatingToItem("I001", 5);
        r.addRatingToItem("I001", 4);
        r.addRatingToItem("I002", 3);
        r.addRatingToItem("I003", 4);
        r.addRatingToItem("I003", 5);

        System.out.println("Menu:");
        r.listMenu();

        System.out.printf("%nAverage rating for Burger: %.2f%n", r.getAverageRatingForItem("I001"));
        System.out.printf("Overall restaurant average rating: %.2f%n", r.getOverallAverageRating());

        System.out.println("\nUpdating price of Pasta and removing Salad...");
        r.updatePrice("I002", 200.00);
        r.removeItemById("I003");

        System.out.println("\nMenu after updates:");
        r.listMenu();
    }
}

class Restaurant {
    private final String name;
    private final List<MenuItem> menu = new ArrayList<>();

    public Restaurant(String name) {
        this.name = name == null ? "" : name;
    }

    public boolean addItem(String id, String itemName, double price) {
        if (id == null || itemName == null) return false;
        if (findById(id) != null) return false;
        menu.add(new MenuItem(id, itemName, Math.max(0.0, price)));
        return true;
    }

    public boolean removeItemById(String id) {
        if (id == null) return false;
        return menu.removeIf(item -> id.equals(item.getId()));
    }

    public MenuItem findById(String id) {
        if (id == null) return null;
        for (MenuItem m : menu) if (id.equals(m.getId())) return m;
        return null;
    }

    public boolean updatePrice(String id, double newPrice) {
        MenuItem m = findById(id);
        if (m == null) return false;
        m.setPrice(Math.max(0.0, newPrice));
        return true;
    }

    public boolean addRatingToItem(String id, int rating) {
        MenuItem m = findById(id);
        if (m == null) return false;
        return m.addRating(rating);
    }

    // average rating for a specific item (0.0 if no ratings or not found)
    public double getAverageRatingForItem(String id) {
        MenuItem m = findById(id);
        if (m == null) return 0.0;
        return m.getAverageRating();
    }

    // overall average across all ratings on all items (0.0 if no ratings)
    public double getOverallAverageRating() {
        List<Integer> all = new ArrayList<>();
        for (MenuItem m : menu) all.addAll(m.getRatings());
        if (all.isEmpty()) return 0.0;
        OptionalDouble avg = all.stream().mapToInt(Integer::intValue).average();
        return avg.isPresent() ? Math.round(avg.getAsDouble() * 100.0) / 100.0 : 0.0;
    }

    public void listMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu is empty.");
            return;
        }
        for (MenuItem m : menu) {
            System.out.printf("%s | %s - %.2f | Avg rating: %.2f%n",
                    m.getId(), m.getName(), m.getPrice(), m.getAverageRating());
        }
    }

    public List<MenuItem> getMenu() {
        return Collections.unmodifiableList(menu);
    }
}

class MenuItem {
    private final String id;
    private String name;
    private double price;
    private final List<Integer> ratings = new ArrayList<>();

    public MenuItem(String id, String name, double price) {
        this.id = id == null ? "" : id;
        this.name = name == null ? "" : name;
        this.price = Math.max(0.0, price);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public List<Integer> getRatings() { return new ArrayList<>(ratings); }

    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setPrice(double price) { this.price = Math.max(0.0, price); }

    // add rating 1..5
    public boolean addRating(int rating) {
        if (rating < 1 || rating > 5) return false;
        ratings.add(rating);
        return true;
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) return 0.0;
        OptionalDouble avg = ratings.stream().mapToInt(Integer::intValue).average();
        return avg.isPresent() ? Math.round(avg.getAsDouble() * 100.0) / 100.0 : 0.0;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %.2f | Ratings: %s", id, name, price, ratings);
    }
}