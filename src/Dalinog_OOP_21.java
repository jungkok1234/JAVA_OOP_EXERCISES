public class Dalinog_OOP_21 {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", "Corolla", 2020, 13.5);    // trunk size in cubic feet
        Vehicle truck = new Truck("Ford", "F-150", 2019, 1500);    // payload capacity in pounds

        car.displayDetails();
        System.out.println();
        truck.displayDetails();
    }
}

class Vehicle {
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String make, String model, int year) {
        this.make = make == null ? "" : make;
        this.model = model == null ? "" : model;
        this.year = year;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    // overridable display
    public void displayDetails() {
        System.out.printf("Vehicle: %s %s (%d)%n", make, model, year);
    }
}

class Car extends Vehicle {
    private double trunkSize; // cubic feet

    public Car(String make, String model, int year, double trunkSize) {
        super(make, model, year);
        this.trunkSize = Math.max(0.0, trunkSize);
    }

    public double getTrunkSize() { return trunkSize; }
    public void setTrunkSize(double trunkSize) { this.trunkSize = Math.max(0.0, trunkSize); }

    @Override
    public void displayDetails() {
        System.out.printf("Car: %s %s (%d) - Trunk size: %.1f cu ft%n", make, model, year, trunkSize);
    }
}

class Truck extends Vehicle {
    private double payloadCapacity; // pounds

    public Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = Math.max(0.0, payloadCapacity);
    }

    public double getPayloadCapacity() { return payloadCapacity; }
    public void setPayloadCapacity(double payloadCapacity) { this.payloadCapacity = Math.max(0.0, payloadCapacity); }

    @Override
    public void displayDetails() {
        System.out.printf("Truck: %s %s (%d) - Payload capacity: %.0f lbs%n", make, model, year, payloadCapacity);
    }
}
