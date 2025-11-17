package pets;

import parent.PetParent;
import java.time.LocalDate;
import java.util.Objects;

public class Pet {

    private String name;
    private LocalDate birthday;
    private PetParent petParent;

    public Pet(String name, LocalDate birthday, PetParent petParent) {
        this.name = name;
        this.birthday = birthday;
        this.petParent = petParent;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public PetParent getPetParent() {
        return petParent;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pet pet = (Pet) o;
        return Objects.equals(name, pet.name) && Objects.equals(petParent, pet.petParent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, petParent);
    }

    @Override
    public String toString() {
        return "Pet{" +
                "name='" + name + '\'' +
                ", birthdayDate=" + birthday +
                ", parent=" + petParent +
                '}';
    }


}
