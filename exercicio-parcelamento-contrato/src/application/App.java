package application;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

import entities.Contrato;
import entities.Parcelas;
import services.ServicoContrato;
import services.ServicoPaypal;

public class App {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Entre os dados do contrato: ");
        System.out.print("Número do contrato: ");
        int numero = sc.nextInt();
        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate data = LocalDate.parse(sc.next(), dtf);
        System.out.print("Valor do contrato: ");
        double valor = sc.nextDouble();

        Contrato contrato = new Contrato(numero, data, valor);

        System.out.print("Digite o número de parcelas: ");
        int n = sc.nextInt();
        System.out.println();

        ServicoContrato servicoContrato = new ServicoContrato(new ServicoPaypal());
        servicoContrato.processamentoContrato(contrato, n);

        System.out.println("Parcelas:");
        for (Parcelas parcelas : contrato.getParcelas()) {
            System.out.println(parcelas);
        }

        sc.close();
    }
}
