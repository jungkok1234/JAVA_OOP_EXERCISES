public class Dalinog_OOP_24 {
    public static void main(String[] args) {
        ElectronicsProduct p1 = new ElectronicsProduct("E100", "Bluetooth Speaker", 2499.00);
        ElectronicsProduct p2 = new ElectronicsProduct("E200", "Smartphone", 15999.00);

        p1.applyDiscountPercent(10);
        p2.applyDiscountAmount(1000);

        System.out.println(p1);
        System.out.println("Final price: " + p1.getFinalPrice());
        System.out.println(p2);
        System.out.println("Final price: " + p2.getFinalPrice());

        WashingMachine wm = new WashingMachine("W300", "SuperWash 7kg", 25999.00, 24); // 24 months warranty
        wm.applyDiscountPercent(5);
        wm.extendWarranty(12);

        System.out.println(wm);
        System.out.println("Final price: " + wm.getFinalPrice());
        System.out.println("Warranty (months): " + wm.getWarrantyMonths());
    }
}

class ElectronicsProduct {
    private String productId;
    private String name;
    private double price;
    private double discountPercent = 0.0;

    public ElectronicsProduct(String productId, String name, double price) {
        this.productId = productId == null ? "" : productId;
        this.name = name == null ? "" : name;
        this.price = Math.max(0.0, price);
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setPrice(double price) { this.price = Math.max(0.0, price); }

    
    public void applyDiscountPercent(double percent) {
        if (percent <= 0) { this.discountPercent = 0.0; return; }
        this.discountPercent = Math.min(100.0, percent);
    }

    
    public void applyDiscountAmount(double amount) {
        if (amount <= 0 || price <= 0) return;
        double pct = (amount / price) * 100.0;
        applyDiscountPercent(pct);
    }

    public void clearDiscount() { this.discountPercent = 0.0; }

    
    public double getFinalPrice() {
        double finalPrice = price * (1.0 - discountPercent / 100.0);
        return Math.max(0.0, Math.round(finalPrice * 100.0) / 100.0);
    }

    @Override
    public String toString() {
        return String.format("Product[%s] %s - Price: %.2f (Discount: %.2f%%)",
                productId, name, price, discountPercent);
    }
}

class WashingMachine extends ElectronicsProduct {
    private int warrantyMonths;

    public WashingMachine(String productId, String name, double price, int warrantyMonths) {
        super(productId, name, price);
        this.warrantyMonths = Math.max(0, warrantyMonths);
    }

    public int getWarrantyMonths() { return warrantyMonths; }


    public void extendWarranty(int months) {
        if (months <= 0) return;
        warrantyMonths += months;
    }

    @Override
    public String toString() {
        return String.format("WashingMachine[%s] %s - Price: %.2f (Warranty: %d months)",
                getProductId(), getName(), getPrice(), warrantyMonths);
    }
}
