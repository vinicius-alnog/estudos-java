package Application;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
import Entities.*;

public class App {
        public static void main(String[] args) throws Exception {
            
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            List<Product> list = new ArrayList<>();
            System.out.print("Enter the number of products: ");
            int N = sc.nextInt();
            System.out.println();

            for (int i = 0; i < N; i++) {
                System.out.println("Product #" + (i+1) + " data:");
                System.out.print("Common, used or imported (c/u/i)? ");
                char typeProduct = sc.next().toUpperCase().charAt(0);
                sc.nextLine();

                if (typeProduct == 'C') {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    Double price = sc.nextDouble();
                    list.add(new Product(name, price));
                } 
                else if (typeProduct == 'U') {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    Double price = sc.nextDouble();
                    System.out.print("Manufacture date (DD/MM/YYYY): ");
                    Date date = sdf.parse(sc.next());
                    list.add(new UsedProduct(name, price, date));
                }
                else {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    Double price = sc.nextDouble();
                    System.out.print("Customs fee: ");
                    Double customsFee = sc.nextDouble();
                    list.add(new ImportedProduct(name, price, customsFee));
                }
                System.out.println();
            }

            System.out.println("PRICE TAGS:");
            for (Product product : list) {
                System.out.println(product.toString());
            }
            
            sc.close();
    }   
}
