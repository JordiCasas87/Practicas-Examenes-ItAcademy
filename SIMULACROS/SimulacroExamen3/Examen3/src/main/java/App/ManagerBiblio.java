package App;

import exception.ErrorFind;
import interfaces.TypeMaterial;
import model.Material;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ManagerBiblio implements TypeMaterial {

    private Set<Material> listMaterial;

    public ManagerBiblio(Set<Material> listMaterial) {
        this.listMaterial = listMaterial;
    }


    @Override
    public void addMaterial(Material material) {
        listMaterial.add(material);
        System.out.println("Material " + material.getTitle() + " Añadido a tu lista de materiales.");
    }

    public Material findMaterial(String title) {
        return listMaterial.stream()
                .filter(material -> material.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElseThrow(() -> new ErrorFind ("Material no encontrado"));

    }

    public void showList() {
        listMaterial.forEach(material -> System.out.println(material.getTitle()));
    }

    public List<Material> showListYear(LocalDate year) {
        return listMaterial.stream()
                .filter(material -> material.getPublicationDate().isAfter(year))
                .collect(Collectors.toList());

    }

}





