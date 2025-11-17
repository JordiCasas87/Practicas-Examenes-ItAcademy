package services;

import exceptions.DuplicateProductException;
import exceptions.ProductNotFoundException;
import models.Product;

import java.util.HashSet;
import java.util.Set;

public class InventoryManager {

    private Set<Product> inventory;

    public InventoryManager(Set<Product> inventory) {
        this.inventory = inventory;
    }


    public void addProduct (Product product) {
        for (Product p : inventory) {
            if (product.getName().equalsIgnoreCase(p.getName())) {
                throw new DuplicateProductException("Producto que ya existe!");
            }
        }
                inventory.add(product);
            }



    public Product findByName(String product) {

        for (Product p : inventory) {
            if (p.getName().equalsIgnoreCase(product)) {
                System.out.println(product + " encontrado.");
                return p;
            }
        }
        throw new ProductNotFoundException("Este producto no existe");

    }


    public int getStock() {
        int stock = inventory.size();
        return stock;
    }


    public Set<Product> getLowStockProducts(int number) {
        Set <Product> lowStock = new HashSet<>();
        for ( Product p : inventory){
            if ( p.getQuantity() < number){
                lowStock.add(p);
            }
        }
        return lowStock;
    }


    public double getTotalInventoryValue(){
        double totalStock = 0;
        for ( Product p :inventory){
            totalStock += p.getQuantity()*p.getPrice();
        }
        return totalStock;
    }


}



