public class Dalinog_OOP_25 {
    public static void main(String[] args) {
        ResidentialBuilding res = new ResidentialBuilding("123 Oak St", 5, 2500.0, 10, 15000.0);
        CommercialBuilding com = new CommercialBuilding("456 Market Ave", 8, 8000.0, 6000.0, 250.0);

        System.out.println(res);
        System.out.printf("Total monthly rent (residential): %.2f%n", res.calculateTotalRentMonthly());

        System.out.println();
        System.out.println(com);
        System.out.printf("Total monthly rent (commercial): %.2f%n", com.calculateTotalRentMonthly());
    }
}

class Building {
    private String address;
    private int numberOfFloors;
    private double totalArea;

    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address == null ? "" : address;
        this.numberOfFloors = Math.max(0, numberOfFloors);
        this.totalArea = Math.max(0.0, totalArea);
    }

    public String getAddress() { return address; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public double getTotalArea() { return totalArea; }

    public void setAddress(String address) { this.address = address == null ? "" : address; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = Math.max(0, numberOfFloors); }
    public void setTotalArea(double totalArea) { this.totalArea = Math.max(0.0, totalArea); }

    @Override
    public String toString() {
        return String.format("Building[address=%s, floors=%d, area=%.2f sqm]", address, numberOfFloors, totalArea);
    }
}

class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double averageRentPerApartment;

    public ResidentialBuilding(String address, int floors, double totalArea, int numberOfApartments, double averageRentPerApartment) {
        super(address, floors, totalArea);
        this.numberOfApartments = Math.max(0, numberOfApartments);
        this.averageRentPerApartment = Math.max(0.0, averageRentPerApartment);
    }

    public int getNumberOfApartments() { return numberOfApartments; }
    public double getAverageRentPerApartment() { return averageRentPerApartment; }

    public void setNumberOfApartments(int n) { this.numberOfApartments = Math.max(0, n); }
    public void setAverageRentPerApartment(double r) { this.averageRentPerApartment = Math.max(0.0, r); }

    public double calculateTotalRentMonthly() {
        double total = numberOfApartments * averageRentPerApartment;
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("Residential%s, apartments=%d, avgRent=%.2f",
                super.toString(), numberOfApartments, averageRentPerApartment);
    }
}

class CommercialBuilding extends Building {
    private double officeSpaceArea;
    private double rentPerSqm;

    public CommercialBuilding(String address, int floors, double totalArea, double officeSpaceArea, double rentPerSqm) {
        super(address, floors, totalArea);
        this.officeSpaceArea = Math.max(0.0, Math.min(officeSpaceArea, totalArea));
        this.rentPerSqm = Math.max(0.0, rentPerSqm);
    }

    public double getOfficeSpaceArea() { return officeSpaceArea; }
    public double getRentPerSqm() { return rentPerSqm; }

    public void setOfficeSpaceArea(double area) { this.officeSpaceArea = Math.max(0.0, Math.min(area, getTotalArea())); }
    public void setRentPerSqm(double rentPerSqm) { this.rentPerSqm = Math.max(0.0, rentPerSqm); }

    
    public double calculateTotalRentMonthly() {
        double total = officeSpaceArea * rentPerSqm;
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("Commercial%s, officeArea=%.2f sqm, rentPerSqm=%.2f",
                super.toString(), officeSpaceArea, rentPerSqm);
    }
}
