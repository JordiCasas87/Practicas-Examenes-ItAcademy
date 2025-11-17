import models.NonPerishableProduct;
import models.PerishableProduct;
import models.Product;
import services.InventoryManager;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class AppMain {

    public static void main(String[] args) {

        PerishableProduct p1= new PerishableProduct("Apple Juice", 1, 10, LocalDate.of(2025,12,1));
        NonPerishableProduct p2 = new NonPerishableProduct("Yerba Mate", 100, 5);

        HashSet <Product> inventarioJordi = new HashSet<>();
        inventarioJordi.add(p1);
        inventarioJordi.add(p2);

        System.out.println(p2.applyDiscount(10,"Descuento Navidad"));
        System.out.println();
        System.out.println(p1.applyDiscount(10,"Descuento Navidad"));
        System.out.println();


        System.out.println(p1.getExpirationDate());
        System.out.println(p1.isExpired());
        System.out.println();

        InventoryManager myManagerJordi = new InventoryManager(inventarioJordi);

        System.out.println("Número de productos en stock");
        System.out.println(myManagerJordi.getStock());

        Set<Product> lowStock = myManagerJordi.getLowStockProducts(10);

        System.out.println("***Lista de productos con poco stock***");
        for (Product p : lowStock){
            System.out.println("- "+p.getName());
        }

        System.out.println();
        System.out.println("El valor total del inventario es: "+ myManagerJordi.getTotalInventoryValue());
        System.out.println();

        System.out.println("Busqueda de producto");
        myManagerJordi.findByName("YERBA MATE");
       // System.out.println("Busqueda de producto que no existe");
       // myManagerJordi.findByName("Ballenas");
        System.out.println();

    }
}
