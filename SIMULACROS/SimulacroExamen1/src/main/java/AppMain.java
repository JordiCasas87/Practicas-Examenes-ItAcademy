import parent.PetParent;
import parent.TrainingType;
import pets.Cat;
import pets.Dog;

import java.time.LocalDate;

public class AppMain {

    public static void main(String[] args) {

        PetParent parent1 = new PetParent("jordi", "934410918", 7693645);
        Dog dog1 = new Dog("Luna", LocalDate.of(2011, 11, 11), parent1);
        Cat cat1 = new Cat("Michi", LocalDate.of(2012, 12, 14), parent1);
        Cat cat2 = new Cat("Paca La Gata", LocalDate.now(), parent1);


        System.out.println(dog1.toString());
        System.out.println(parent1.toString());


        dog1.train(TrainingType.TREADMILL);
        cat1.train(TrainingType.AGILITY);


        System.out.println("El gato " + cat1.getName()+ " tiene estado de vacunación en: " +cat1.isVaccinated());
        cat1.vaccinate();
        System.out.println("El gato " + cat1.getName()+ " tiene estado de vacunación en: " +cat1.isVaccinated());
        cat2.vaccinate();





    }
}
