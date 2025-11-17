package model;

import java.time.LocalDate;

public class Book extends Material {

    public Book(String title, String autor, LocalDate publicationDate) {
        super(title, autor, publicationDate);
    }


    @Override
    public String toString() {
        return "Book{} " + super.toString();
    }
}
