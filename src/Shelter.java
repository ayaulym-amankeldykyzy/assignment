public class Shelter {
    private Pet[] pets;
    private int size;

    public Shelter(int capacity) {
        pets = new Pet[capacity];
        size = 0;
    }

    public void addPet(Pet pet) {
        pets[size++] = pet;
    }

    public void showAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(pets[i]);
        }
    }

    public void filterByAge(int minAge) {
        for (int i = 0; i < size; i++) {
            if (pets[i].getAge() >= minAge) {
                System.out.println(pets[i]);
            }
        }
    }

    public void adopt(int index) {
        pets[index].adopt();
    }
}
