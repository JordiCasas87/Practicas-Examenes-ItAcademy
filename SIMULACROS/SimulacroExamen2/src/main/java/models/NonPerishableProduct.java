package models;

public class NonPerishableProduct extends Product{


    public NonPerishableProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }


    public double applyDiscount(double discount, String nameDiscount) {
        double totalDiscount = ((this.getPrice() / 100)*discount);
        double finalPrice = this.getPrice()-totalDiscount;
        System.out.println(nameDiscount);
        return finalPrice;
    }


    @Override
    public String toString() {
        return "NonPerishableProduct{} " + super.toString();
    }
}
