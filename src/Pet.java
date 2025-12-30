import java.util.Objects;

public class Pet {
    private String name;
    private int age;
    private boolean adopted;

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
        this.adopted = false;
    }

    public int getAge() {
        return age;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void adopt() {
        adopted = true;
    }

    @Override
    public String toString() {
        return name + " (" + age + ", adopted=" + adopted + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pet)) return false;
        Pet pet = (Pet) o;
        return age == pet.age && Objects.equals(name, pet.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
