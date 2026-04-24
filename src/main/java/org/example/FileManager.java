package org.example;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static List<Product> loadProducts() {

        List<Product> products = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/main/resources/products.csv"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                String sku = parts[0];
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                String department = parts[3];

                Product product = new Product(sku, name, price, department);

                products.add(product);
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return products;
    }
}