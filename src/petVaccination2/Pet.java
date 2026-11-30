package petVaccination2;



public class Pet {

    int petId;
    String name;
    String species;
    int age;
    int ownerId;

    public Pet(int petId, String name, String species, int age, int ownerId) {

        this.petId = petId;
        this.name = name;
        this.species = species;
        this.age = age;
        this.ownerId = ownerId;
    }

    public void display() {
        System.out.println("Pet ID: " + petId);
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Owner ID: " + ownerId);
    }
}