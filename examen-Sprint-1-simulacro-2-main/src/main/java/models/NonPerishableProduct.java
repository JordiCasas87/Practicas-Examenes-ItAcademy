package models;

import interfaces.DiscountApplier;

public class NonPerishableProduct extends Product implements DiscountApplier {

    public NonPerishableProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }


    public double applyDiscount(double discount, String message) {
        System.out.println(message);

        return ( super.getPrice() * (discount + 2)) / 100;

    }


}
