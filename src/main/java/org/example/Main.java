package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Load products from file
        ArrayList<Product> products =
                (ArrayList<Product>) FileManager.loadProducts();

        // Create ONE cart
        ShoppingCart cart = new ShoppingCart();

        boolean running = true;

        while (running) {

            System.out.println("\n===== ONLINE STORE =====");
            System.out.println("1. Display Products");
            System.out.println("2. Search by Name");
            System.out.println("3. Search by Price");
            System.out.println("4. Search by Department");
            System.out.println("5. Add to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Remove from Cart");
            System.out.println("8. Checkout");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    displayProducts(products);
                    break;

                case 2:
                    searchByName(products, scanner);
                    break;

                case 3:
                    searchByPrice(products, scanner);
                    break;

                case 4:
                    searchByDepartment(products, scanner);
                    break;

                case 5:
                    addToCart(products, cart, scanner);
                    break;

                case 6:
                    cart.displayCart();
                    break;

                case 7:
                    System.out.print("Enter SKU to remove: ");
                    String sku = scanner.nextLine();
                    cart.removeProduct(sku);
                    break;
                case 8:

                    System.out.println("\n===== CHECKOUT =====");
                    System.out.println("Choose payment method:");
                    System.out.println("1. Cash");
                    System.out.println("2. Card");
                    System.out.print("Enter option: ");

                    int method = scanner.nextInt();
                    scanner.nextLine();

                    if (method == 1) {

                        System.out.print("Enter cash amount: ");
                        double cash = scanner.nextDouble();
                        scanner.nextLine();

                        cart.checkoutCash(cash);

                    } else if (method == 2) {

                        cart.checkoutCard();

                    } else {
                        System.out.println("Invalid option.");
                    }

                    break;

                case 9:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    //  DISPLAY PRODUCTS
    public static void displayProducts(ArrayList<Product> products) {

        System.out.println("\n===== PRODUCTS =====");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    //  SEARCH BY NAME
    public static void searchByName(ArrayList<Product> products, Scanner scanner) {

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

    //     SEARCH BY PRICE
    public static void searchByPrice(ArrayList<Product> products, Scanner scanner) {

        System.out.print("Enter max price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        boolean found = false;

        for (Product p : products) {

            if (p.getPrice() <= price) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found under that price.");
        }
    }

    // SEARCH BY DEPARTMENT
    public static void searchByDepartment(ArrayList<Product> products, Scanner scanner) {

        System.out.print("Enter department: ");
        String dept = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Product p : products) {

            if (p.getDepartment().toLowerCase().contains(dept)) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found in that department.");
        }
    }

    // ADD TO CART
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