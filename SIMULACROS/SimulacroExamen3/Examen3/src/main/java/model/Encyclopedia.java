package model;

import java.time.LocalDate;

public class Encyclopedia extends Material {

    private int numberVolume;

    public Encyclopedia(String title, String autor, LocalDate publicationDate, int numberVolume) {
        super(title, autor, publicationDate);
        this.numberVolume = numberVolume;
    }



    @Override
    public String toString() {
        return "Encyclopedia{" +
                "numberVolume=" + numberVolume +
                "} " + super.toString();
    }
}
