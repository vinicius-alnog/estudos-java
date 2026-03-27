package Entities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class UsedProduct extends Product {

    private Date manufactureDate;

    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    // CONSTRUTORES
    public UsedProduct() {}
    public UsedProduct(String name, Double price, Date manufactureDate) {
        super(name, price);
        this.manufactureDate = manufactureDate;
    }

    // GETTER E SETTER
    public Date getManufactureDate() { return manufactureDate; }
    public void setManufactureDate(Date manufactureDate) { this.manufactureDate = manufactureDate; }
    
    // TOSTRING
    @Override
    public String toString() {
        return getName() + " (used) $ " + String.format("%.2f", getPrice()) + " Manufacture date: " +
        sdf.format(manufactureDate);

    }    
}
