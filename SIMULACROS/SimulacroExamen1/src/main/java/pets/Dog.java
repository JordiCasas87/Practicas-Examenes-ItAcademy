package pets;

import exceptions.TooYoungToVaccinateException;
import interfaces.Training;
import parent.PetParent;
import parent.TrainingType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Dog extends Pet implements Training {

    private boolean vaccinated;

    public Dog(String name, LocalDate birthdayDate, PetParent parent) {
        super(name, birthdayDate, parent);
        this.vaccinated = false;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void vaccinate () {
        long ageDog = ChronoUnit.DAYS.between(getBirthday(), LocalDate.now());
        if (ageDog < 50) {
            throw new TooYoungToVaccinateException("Este perro no se puede vacunar");
        } else {
            this.vaccinated = true;
        }
    }

    public void train(TrainingType training){
        System.out.println(getName() + " is training"+ training);

    }

    @Override
    public String toString() {
        return "Dog{" +
                "vacunated=" + vaccinated+
                "} " + super.toString();
    }
}
