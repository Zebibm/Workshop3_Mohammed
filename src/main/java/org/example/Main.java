package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Product> products =
                (ArrayList<Product>) FileManager.loadProducts();

        ShoppingCart cart = new ShoppingCart();

        boolean running = true;

        while (running) {

            System.out.println("\n===== ONLINE STORE =====");
            System.out.println("1. Display Products");
            System.out.println("2. Search Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Remove from Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    displayProducts(products);
                    break;

                case 2:
                    searchProducts(products, scanner);
                    break;

                case 3:
                    addToCart(products, cart, scanner);
                    break;

                case 4:
                    cart.displayCart();
                    break;

                case 5:
                    System.out.print("Enter SKU to remove: ");
                    String sku = scanner.nextLine();
                    cart.removeProduct(sku);
                    break;

                case 6:
                    System.out.print("Enter payment amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    cart.checkout(amount);
                    break;

                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    // Show products
    public static void displayProducts(ArrayList<Product> products) {

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Search
    public static void searchProducts(ArrayList<Product> products, Scanner scanner) {

        System.out.print("Enter product name: ");
        String input = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Product p : products) {

            if (p.getName().toLowerCase().contains(input)) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found.");
        }
    }

    // Add to cart
    public static void addToCart(ArrayList<Product> products,
                                 ShoppingCart cart,
                                 Scanner scanner) {

        System.out.print("Enter SKU: ");
        String sku = scanner.nextLine();

        for (Product p : products) {

            if (p.getSku().equalsIgnoreCase(sku)) {
                cart.addProduct(p);
                System.out.println("Added: " + p.getName());
                return;
            }
        }

        System.out.println("Product not found.");
    }
}