package models;

import java.time.LocalDate;

public class PerishableProduct extends Product {

    private LocalDate expirationDate;

    public PerishableProduct(String name, double price, int quantity, LocalDate expirationDate) {
        super(name, price, quantity);
        this.expirationDate = expirationDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }


    public boolean isExpired() {
        boolean expiration = expirationDate.isBefore(LocalDate.now());
        return expiration;
    }

    public double applyDiscount(double discount, String nameDiscount) {
        discount = discount+2;
        double totalDiscount = ((this.getPrice() / 100)*discount);
        double finalPrice = this.getPrice()-totalDiscount;
        System.out.println(nameDiscount);
        return finalPrice;
    }

    @Override
    public String toString() {
        return "PerishableProduct{" +
                "expirationDate=" + expirationDate +
                "} " + super.toString();
    }
}
