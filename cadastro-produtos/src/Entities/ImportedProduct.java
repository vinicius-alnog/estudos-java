package Entities;

public class ImportedProduct extends Product {

    private Double customsFee;

    // CONSTRUTORES
    public ImportedProduct() { super(); }
    public ImportedProduct(String name, Double price, Double customsFee) {
        super(name, price);
        this.customsFee = customsFee;
    }

    // GETTER E SETTER 
    public Double getCustomsFee() { return customsFee; }
    public void setCustomsFee(Double customsFee) { this.customsFee = customsFee; }

    public Double totalPrice() {
        return price + customsFee;
    }

    // TOSTRING
    @Override
    public String toString() {
        return getName() + " $ " + String.format("%.2f", totalPrice()) + " (Customs fee: $ "
        + String.format("%.2f", customsFee) + ")";
    } 

    
}
