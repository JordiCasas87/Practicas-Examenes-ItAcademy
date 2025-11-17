package pets;

import exceptions.TooYoungToVaccinateException;
import interfaces.Training;
import parent.PetParent;
import parent.TrainingType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Cat extends Pet implements Training {

    boolean vaccinated;

    public Cat(String name, LocalDate birthdayDate, PetParent parent) {
        super(name, birthdayDate, parent);
        this.vaccinated = false;
    }


    public boolean isVaccinated() {
        return vaccinated;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }


    public void vaccinate () {
        long ageCat = ChronoUnit.DAYS.between(getBirthday(), LocalDate.now());
        if (ageCat < 50) {
            throw new TooYoungToVaccinateException("Este gato no se puede vacunar");
        } else {
            this.vaccinated = true;
        }
    }

    public void train (TrainingType training){
        System.out.println(getName() + " is training"+ training);

    }
    @Override
    public String toString() {
        return "Cat{" +
                "vacunated=" + vaccinated +
                "} " + super.toString();
    }
}


