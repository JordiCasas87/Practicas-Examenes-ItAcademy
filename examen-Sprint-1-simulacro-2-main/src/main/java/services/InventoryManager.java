package services;

import exceptions.DuplicateProductException;
import exceptions.ProductNotFoundException;
import models.Product;

import java.util.Set;
import java.util.stream.Collectors;

public class InventoryManager {

    private Set<Product> inventory;

    public InventoryManager(Set<Product> inventory) {
        this.inventory = inventory;
    }

    public void addProduct(Product product) {

        if ( !inventory.add(product) ) {
            throw new DuplicateProductException();
        }
        inventory.add(product);
    }

    public Product findByName(String name){
            return inventory.stream()
                    .filter(p -> p.getName().equalsIgnoreCase(name))
                    .findFirst()
                    .orElseThrow(() -> new ProductNotFoundException());


    }

    public Set<Product> getLowStockProducts(int lowStock) {

        return inventory.stream()
                .filter(p -> p.getQuantity() < lowStock)
                .collect(Collectors.toSet());

    }

    public double getTotalInventoryValue() {

        return inventory.stream()
                .mapToDouble(p -> (p.getQuantity() * p.getPrice()))
                .sum();
    }

    public int getStock() {
        return inventory.size();
    }

}
