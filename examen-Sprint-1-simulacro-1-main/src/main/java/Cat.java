import exceptions.TooYoungToVaccinateException;

import java.time.LocalDate;

public class Cat extends Pet {
    public Cat(String name, LocalDate birthday, PetParent petParent) {
        super(name, birthday, petParent);
    }

    @Override
    public void vaccinate() {
        if (!getBirthday().isBefore(LocalDate.now().minusDays(40))) {
            throw new TooYoungToVaccinateException();
        }

        setVaccinate(true);
    }
}
