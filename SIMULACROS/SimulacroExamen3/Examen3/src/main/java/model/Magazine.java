package model;

import java.time.LocalDate;

public class Magazine extends Material {

    private int releaseNum;

    public Magazine(String title, String autor, LocalDate publicationDate, int releaseNum) {
        super(title, autor, publicationDate);
        this.releaseNum = releaseNum;
    }



    @Override
    public String toString() {
        return "Magazine{" +
                "releaseNum=" + releaseNum +
                "} " + super.toString();
    }
}
