package model;

import java.time.LocalDate;
import java.util.Objects;

public class Material {

    private String title;
    private String autor;
    private LocalDate publicationDate;

    public Material(String title, String autor, LocalDate publicationDate) {
        this.title = title;
        this.autor = autor;
        this.publicationDate = publicationDate;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Material material = (Material) o;
        return Objects.equals(title, material.title) && Objects.equals(autor, material.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, autor);
    }

    @Override
    public String toString() {
        return "Material{" +
                "title='" + title + '\'' +
                ", autor='" + autor + '\'' +
                ", publicationDate=" + publicationDate +
                '}';
    }
}
