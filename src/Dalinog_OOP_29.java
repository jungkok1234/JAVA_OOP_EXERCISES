public class Dalinog_OOP_29 {
    public static void main(String[] args) {
        Dog rex = new Dog("Rex", 3, "Rubber Ball");
        Bird tweety = new Bird("Tweety", 1, 25.0);
        Bird polly = new Bird("Polly", 8, 55.0); 

        rex.displayDetails();
        System.out.printf(" -> Age in human years: %.1f%n%n", rex.ageInHumanYears());

        tweety.displayDetails();
        System.out.printf(" -> Age in human years: %.1f%n%n", tweety.ageInHumanYears());

        polly.displayDetails();
        System.out.printf(" -> Age in human years: %.1f%n", polly.ageInHumanYears());
    }
}

class Pet {
    private String name;
    private String species;
    private int age;

    public Pet(String name, String species, int age) {
        this.name = name == null ? "" : name;
        this.species = species == null ? "" : species;
        this.age = Math.max(0, age);
    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name == null ? "" : name; }
    public void setSpecies(String species) { this.species = species == null ? "" : species; }
    public void setAge(int age) { this.age = Math.max(0, age); }

    
    public double ageInHumanYears() {
        return age * 7.0;
    }

    public void displayDetails() {
        System.out.printf("%s | Species: %s | Age: %d years", name, species, age);
    }

    @Override
    public String toString() {
        return String.format("Pet[name=%s,species=%s,age=%d]", name, species, age);
    }
}

class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy == null ? "" : favoriteToy;
    }

    public String getFavoriteToy() { return favoriteToy; }
    public void setFavoriteToy(String favoriteToy) { this.favoriteToy = favoriteToy == null ? "" : favoriteToy; }

    
    @Override
    public double ageInHumanYears() {
        int a = getAge();
        if (a <= 0) return 0.0;
        if (a <= 2) return a * 10.5;
        return 21.0 + (a - 2) * 4.0;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf(" | Favorite toy: %s", favoriteToy);
    }
}

class Bird extends Pet {
    private double wingspanCm;

    public Bird(String name, int age, double wingspanCm) {
        super(name, "Bird", age);
        this.wingspanCm = Math.max(0.0, wingspanCm);
    }

    public double getWingspanCm() { return wingspanCm; }
    public void setWingspanCm(double wingspanCm) { this.wingspanCm = Math.max(0.0, wingspanCm); }

    
    @Override
    public double ageInHumanYears() {
        double factor = wingspanCm >= 50.0 ? 5.0 : 4.0;
        return getAge() * factor;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf(" | Wingspan: %.1f cm", wingspanCm);
    }
}
