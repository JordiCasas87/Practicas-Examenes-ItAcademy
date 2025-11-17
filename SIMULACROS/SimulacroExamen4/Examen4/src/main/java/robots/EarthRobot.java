package robots;

import interficie.ResistanceEvaluable;
import model.TypeTractionEarth;

import java.time.LocalDate;
import java.util.Objects;

public class EarthRobot extends Robot implements ResistanceEvaluable {

    private double velocity;
    private TypeTractionEarth traction;

    public EarthRobot(String name, String constructor, LocalDate fabricAge, LocalDate registerDate, double velocity, TypeTractionEarth traction) {
        super(name, constructor, fabricAge, registerDate);
        this.velocity = velocity;
        this.traction = traction;
    }


    public double getVelocity() {
        return velocity;
    }

    public void setVelocity(double velocity) {
        this.velocity = velocity;
    }

    public TypeTractionEarth getTraction() {
        return traction;
    }

    public void setTraction(TypeTractionEarth traction) {
        this.traction = traction;
    }

    @Override
    public String getTechnicalDescription() {
        //"TankBot, fabricado por RoboCorp en 2022, usa tracción ORUGAS y alcanza hasta 40 km/h."
        return super.getName()+ " fabricado por "+super.getConstructor()+ " en " + super.getFabricAge() + " usa traccion " +traction+" y alcanza "+velocity+" km/h.";

    }

    @Override
    public String toString() {
        return "EarthRobot{" +
                "velocity=" + velocity +
                ", traction=" + traction +
                "} " + super.toString();
    }

    @Override
    public String getResistanceReport() {
        if (traction == TypeTractionEarth.ORUGA){
           return super.getName() +": con traccion: "+ traction +". Apto para la competición";
        }
        return super.getName() +": con traccion: "+ traction +". NO Apto para la competición";

    }
}
