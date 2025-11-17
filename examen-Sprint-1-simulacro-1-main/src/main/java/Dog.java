import exceptions.TooYoungToVaccinateException;

import java.time.LocalDate;

public class Dog extends Pet implements Training {
    public Dog(String name, LocalDate birthday, PetParent petParent) {
        super(name, birthday, petParent);
    }

    @Override
    public void vaccinate() {

        if (!getBirthday().isBefore(LocalDate.now().minusDays(50))) {
            throw new TooYoungToVaccinateException();
        }
        setVaccinate(true);
    }

    @Override
    public void train(TrainingType trainingType) {
        System.out.println(getName() + " is training" + trainingType);
    }


}
