public class Dalinog_OOP_2 {
    public static void main(String[] args) {
       
        Dog dog1 = new Dog("Rex", "German Shepherd");
        Dog dog2 = new Dog("Bella", "Labrador");

       
        dog1.setName("Max");
        dog1.setBreed("Belgian Malinois");

        dog2.setName("Luna");
        dog2.setBreed("Golden Retriever");

     
        System.out.println("Dog 1: " + dog1.getName() + " - " + dog1.getBreed());
        System.out.println("Dog 2: " + dog2.getName() + " - " + dog2.getBreed());
    }
}

class Dog {
    private String name;
    private String breed;

    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    public String getName() { return name; }
    public String getBreed() { return breed; }

    public void setName(String name) { this.name = name; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return name + " (" + breed + ")";
    }
}