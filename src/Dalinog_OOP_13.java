import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dalinog_OOP_13 {
    public static void main(String[] args) {
        Inventory inv = new Inventory();

        inv.addProduct(new Product("P001", "Widget", 50, 10));
        inv.addProduct(new Product("P002", "Gadget", 5, 10));
        inv.addProduct(new Product("P003", "Doohickey", 12, 5));

        System.out.println("All products:");
        inv.listProducts();

        System.out.println("\nSimulate sales (reduce stock)...");
        inv.decrementQuantity("P001", 45);
        inv.decrementQuantity("P002", 3);

        System.out.println("\nLow inventory items:");
        for (Product p : inv.lowInventory()) {
            System.out.println(p);
        }

        System.out.println("\nRestocking P002 by 20");
        inv.restock("P002", 20);

        System.out.println("\nFinal products:");
        inv.listProducts();
    }
}

class Product {
    private final String id;
    private String name;
    private int quantity;
    private int lowThreshold; // below or equal considered low

    public Product(String id, String name, int quantity, int lowThreshold) {
        this.id = id == null ? "" : id;
        this.name = name == null ? "" : name;
        this.quantity = Math.max(0, quantity);
        this.lowThreshold = Math.max(0, lowThreshold);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getLowThreshold() { return lowThreshold; }

    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setQuantity(int quantity) { this.quantity = Math.max(0, quantity); }
    public void setLowThreshold(int lowThreshold) { this.lowThreshold = Math.max(0, lowThreshold); }

    public void increase(int amount) {
        if (amount > 0) quantity += amount;
    }

    public boolean decrease(int amount) {
        if (amount <= 0) return false;
        if (amount > quantity) return false;
        quantity -= amount;
        return true;
    }

    public boolean isLow() {
        return quantity <= lowThreshold;
    }

    @Override
    public String toString() {
        return String.format("%s - %s: qty=%d (lowThreshold=%d)", id, name, quantity, lowThreshold);
    }
}

class Inventory {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        if (p == null) return;
        if (findById(p.getId()) != null) return; // avoid duplicates
        products.add(p);
    }

    public boolean removeProductById(String id) {
        if (id == null) return false;
        return products.removeIf(p -> id.equals(p.getId()));
    }

    public Product findById(String id) {
        if (id == null) return null;
        for (Product p : products) if (id.equals(p.getId())) return p;
        return null;
    }

    public boolean restock(String id, int amount) {
        Product p = findById(id);
        if (p == null || amount <= 0) return false;
        p.increase(amount);
        return true;
    }

    public boolean decrementQuantity(String id, int amount) {
        Product p = findById(id);
        if (p == null) return false;
        return p.decrease(amount);
    }

    public List<Product> lowInventory() {
        List<Product> low = new ArrayList<>();
        for (Product p : products) if (p.isLow()) low.add(p);
        return Collections.unmodifiableList(low);
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Product p : products) System.out.println(p);
    }
}
