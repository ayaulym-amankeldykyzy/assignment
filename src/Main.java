public class Main {
    public static void main(String[] args) {

        Shelter shelter = new Shelter(3);

        shelter.addPet(new Pet("Dog", 3));
        shelter.addPet(new Pet("Cat", 1));
        shelter.addPet(new Pet("Parrot", 2));

        Adopter adopter = new Adopter("Ali");

        System.out.println("All pets:");
        shelter.showAll();

        System.out.println("\nPets age >= 2:");
        shelter.filterByAge(2);

        shelter.adopt(1);
        System.out.println("\nAfter adoption:");
        shelter.showAll();
    }
}