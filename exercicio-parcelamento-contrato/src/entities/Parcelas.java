package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Parcelas {

    private static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate data;
    private Double quantia;
    
    public Parcelas(LocalDate data, Double quantia) {
        this.data = data;
        this.quantia = quantia;
    }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public Double getQuantia() { return quantia; }
    public void setQuantia(Double quantia) { this.quantia = quantia; }   

    @Override
    public String toString() {
        return data.format(dtf) + " - " + String.format("%.2f", quantia);
    }
}
