package robots;

import model.TypeTractionWater;

import java.time.LocalDate;
import java.util.Objects;

public class WaterRobot extends Robot {

    private double profundity;
    private TypeTractionWater propulsion;

    public WaterRobot(String name, String constructor, LocalDate fabricAge, LocalDate registerDate, double profundity, TypeTractionWater propulsion) {
        super(name, constructor, fabricAge, registerDate);
        this.profundity = profundity;
        this.propulsion = propulsion;
    }

    public double getProfundity() {
        return profundity;
    }

    public void setProfundity(double profundity) {
        this.profundity = profundity;
    }

    public TypeTractionWater getPropulsion() {
        return propulsion;
    }

    public void setPropulsion(TypeTractionWater propulsion) {
        this.propulsion = propulsion;
    }


    @Override
    public String getTechnicalDescription() {
        return super.getName()+ " fabricado por "+super.getConstructor()+ " en " + super.getFabricAge() + " usa propulsión " +propulsion +" y alcanza una profundidad de"+profundity+" m.";
    }


    @Override
    public String toString() {
        return "WaterRobot{" +
                "profundity=" + profundity +
                ", propulsion=" + propulsion +
                "} " + super.toString();
    }
}


