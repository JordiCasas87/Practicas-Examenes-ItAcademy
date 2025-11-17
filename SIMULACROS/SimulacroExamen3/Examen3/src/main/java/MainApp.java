import App.ManagerBiblio;
import model.Book;
import model.Encyclopedia;
import model.Magazine;
import model.Material;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {


        Book book1 = new Book("Pablo come castañas","Paca la piraña", LocalDate.of(2024,10,15));
        Magazine magazine1 = new Magazine ("VOGUE","Pamela la reportera", LocalDate.of(2023,10,7),12);
        Encyclopedia encyclopedia1 = new Encyclopedia("Esparta","Pepe", LocalDate.of(2000,12,12),5);

        HashSet <Material> listMaterial = new HashSet<>();
        listMaterial.add(book1);
        listMaterial.add(magazine1);
        listMaterial.add(encyclopedia1);

        System.out.println(listMaterial);

        System.out.println(magazine1.toString());
        System.out.println(book1.getTitle());

        ManagerBiblio manager1 = new ManagerBiblio(listMaterial);

        System.out.println("Añadir Material");
        Book book2 = new Book("La Mucha-Cienta", "Jordi", LocalDate.of(2019,12,13));
        manager1.addMaterial(book2);
        System.out.println();



        System.out.println("Búsqueda por nombre");
        System.out.println(manager1.findMaterial("Esparta"));
        System.out.println();


        System.out.println("Mostrar lista de Materiales por titulo");
        manager1.showList();
        System.out.println();

        System.out.println("Mostral lista de materiales despues de un año");
        List<Material> materialListYear = manager1.showListYear(LocalDate.of(2023,10,7));

        for (Material m : materialListYear){
            System.out.println(m.getTitle());
        }

        System.out.println();
        System.out.println(("Busqueda de un título inexistente"));
        manager1.findMaterial("Doraemon");


    }

}
