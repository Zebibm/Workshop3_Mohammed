package org.example;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> cartItems;

    // Constructor
    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }

    // Add product
    public void addProduct(Product product) {
        cartItems.add(product);
    }

    // Remove product by SKU
    public void removeProduct(String sku) {

        for (int i = 0; i < cartItems.size(); i++) {

            if (cartItems.get(i).getSku().equalsIgnoreCase(sku)) {
                cartItems.remove(i);
                System.out.println("Removed: " + sku);
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    // Calculate total
    public double getTotal() {

        double total = 0;

        for (Product p : cartItems) {
            total += p.getPrice();
        }

        return total;
    }

    // Display cart
    public void displayCart() {

        System.out.println("\n===== YOUR CART =====");

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (Product p : cartItems) {
            System.out.println(p);
        }

        System.out.println("---------------------");
        System.out.println("TOTAL: $" + getTotal());
    }

    // CHECKOUT (EXCEEDING FEATURE)
    public void checkout(double amountPaid) {

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double total = getTotal();

        if (amountPaid < total) {
            System.out.println("Not enough money. Total is $" + total);
            return;
        }

        double change = amountPaid - total;

        // RECEIPT
        System.out.println("\n===== RECEIPT =====");

        for (Product p : cartItems) {
            System.out.println(p);
        }

        System.out.println("---------------------");
        System.out.println("TOTAL: $" + total);
        System.out.println("PAID: $" + amountPaid);
        System.out.println("CHANGE: $" + change);

        // Clear cart after purchase
        cartItems.clear();

        System.out.println("Thank you for your purchase!");
    }
}