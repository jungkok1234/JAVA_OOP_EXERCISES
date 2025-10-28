import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dalinog_OOP_22 {
    public static void main(String[] args) {
        Customer c = new Customer("Alice", "alice@example.com");
        c.addPurchase("Book", 29.99);
        c.addPurchase("Shoes", 79.50);
        System.out.printf("%s total expenditure: %.2f%n", c.getName(), c.getTotalExpenditure());

        LoyalCustomer lc = new LoyalCustomer("Bob", "bob@example.com", 0.10); // 10% discount
        lc.addPurchase("Laptop", 1200.00);
        lc.addPurchase("Mouse", 25.00);
        System.out.printf("%s total before discount: %.2f%n", lc.getName(), lc.getTotalExpenditure());
        System.out.printf("%s total after %.0f%% discount: %.2f%n",
                lc.getName(), lc.getDiscountRate() * 100, lc.getTotalAfterDiscount());
    }
}

class Purchase {
    private final String description;
    private final double amount;
    private final LocalDateTime date;

    public Purchase(String description, double amount) {
        this.description = description == null ? "" : description;
        this.amount = Math.max(0.0, amount);
        this.date = LocalDateTime.now();
    }

    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("%s: %.2f (%s)", description, amount, date.format(f));
    }
}

class Customer {
    private String name;
    private String email;
    private final List<Purchase> purchases = new ArrayList<>();

    public Customer(String name, String email) {
        this.name = name == null ? "" : name;
        this.email = email == null ? "" : email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setEmail(String email) { this.email = email == null ? "" : email; }

    public void addPurchase(String description, double amount) {
        if (description == null || amount <= 0) return;
        purchases.add(new Purchase(description, amount));
    }

    public List<Purchase> getPurchases() {
        return Collections.unmodifiableList(purchases);
    }

    public double getTotalExpenditure() {
        double sum = 0.0;
        for (Purchase p : purchases) sum += p.getAmount();
        return Math.round(sum * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("Customer[name=%s,email=%s,purchases=%d]", name, email, purchases.size());
    }
}

class LoyalCustomer extends Customer {
    private double discountRate; // 0.0 .. 1.0

    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        setDiscountRate(discountRate);
    }

    public double getDiscountRate() { return discountRate; }
    public void setDiscountRate(double discountRate) {
        this.discountRate = Math.max(0.0, Math.min(1.0, discountRate));
    }

    // total after applying discount to the total expenditure
    public double getTotalAfterDiscount() {
        double total = getTotalExpenditure();
        double discounted = total * (1.0 - discountRate);
        return Math.round(discounted * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("LoyalCustomer[name=%s,email=%s,discount=%.2f%%]",
                getName(), getEmail(), discountRate * 100.0);
    }
}
