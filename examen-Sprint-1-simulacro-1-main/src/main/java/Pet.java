import java.time.LocalDate;

public abstract class Pet {

    private String name;
    private LocalDate birthday;
    private PetParent petParent;
    private boolean vaccinate;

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

    public boolean isVaccinated() {
        return vaccinate;
    }

    public void setVaccinate(boolean vaccinate) {
        this.vaccinate = vaccinate;
    }

    public abstract void vaccinate();

}
