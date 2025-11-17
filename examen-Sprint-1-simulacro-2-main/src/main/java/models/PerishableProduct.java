package models;

import interfaces.DiscountApplier;

import java.time.LocalDate;

public class PerishableProduct extends Product implements DiscountApplier {

    private LocalDate expiration;

    public PerishableProduct(String name, double price, int quantity, LocalDate expiration) {
        super(name, price, quantity);
        this.expiration = expiration;
    }

    public boolean isExpired() {
        return LocalDate.now().equals(expiration);
    }

    public LocalDate getExpirationDate() {
        return expiration;
    }

    @Override
    public double applyDiscount(double discount, String message) {
        System.out.println(message);
         return ( super.getPrice() * (discount + 2)) / 100;

    }
}
