package robots;

import interficie.ResistanceEvaluable;

import java.time.LocalDate;
import java.util.Objects;

public class WindRobot extends Robot implements ResistanceEvaluable {

    //Aéreo Altitud máxima (m), autonomía de vuelo (minutos)

    private double hight;
    private double autonomy;

    public WindRobot(String name, String constructor, LocalDate fabricAge, LocalDate registerDate, double hight, double autonomy) {
        super(name, constructor, fabricAge, registerDate);
        this.hight = hight;
        this.autonomy = autonomy;
    }


    public double getHight() {
        return hight;
    }

    public void setHight(double hight) {
        this.hight = hight;
    }

    public double getAutonomy() {
        return autonomy;
    }

    public void setAutonomy(double autonomy) {
        this.autonomy = autonomy;
    }


    @Override
    public String getTechnicalDescription() {
        return super.getName()+ " fabricado por "+super.getConstructor()+ " en " + super.getFabricAge() + " y alcanza una altura  de"+ hight+"con una autonomia de " + autonomy+ "horas.";
    }

    @Override
    public String toString() {
        return "WindRobot{" +
                "hight=" + hight +
                ", autonomy=" + autonomy +
                "} " + super.toString();
    }

    @Override
    public String getResistanceReport() {
        if (autonomy >60){
            return super.getName() +": con autonomia de: " +autonomy+ " minutos. Apto para la competición";
        }
            return super.getName() +": con autonomia de: " +autonomy+ " minutos. NO Apto para la competición";
    }
}
