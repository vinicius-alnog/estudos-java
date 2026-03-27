package Entities;

public class Product {

    private String name;
    protected Double price;

    // CONSTRUTORES
    public Product() {}
    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    // GETTERS E SETTERS 
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price;}
    public void setPrice(Double price) { this.price = price; }

    @Override
    public String toString() {
        return name + " $ " + String.format("%.2f", price);
    }

    
}
