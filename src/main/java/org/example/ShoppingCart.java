package org.example;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> cartItems = new ArrayList<>();

    // ADD
    public void addProduct(Product product) {
        cartItems.add(product);
    }

    //  REMOVE
    public void removeProduct(String sku) {

        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getSku().equalsIgnoreCase(sku)) {
                System.out.println("Removed: " + cartItems.get(i).getName());
                cartItems.remove(i);
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    //  TOTAL
    public double getTotal() {

        double total = 0;

        for (Product p : cartItems) {
            total += p.getPrice();
        }

        return total;
    }

    // DISPLAY CART
    public void displayCart() {

        System.out.println("\n===== YOUR CART =====");

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (Product p : cartItems) {
            System.out.println(p);
        }

        System.out.println("-------------------");
        System.out.println("TOTAL: $" + getTotal());
    }

    // CASH CHECKOUT
    public void checkoutCash(double amountPaid) {

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double total = getTotal();

        if (amountPaid < total) {
            System.out.println("Not enough cash.");
            return;
        }

        double change = amountPaid - total;

        printReceipt("Cash", amountPaid, change);
    }

    // CARD CHECKOUT
    public void checkoutCard() {

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double total = getTotal();

        System.out.println("Card payment approved.");

        printReceipt("Card", total, 0);
    }

    //  RECEIPT SYSTEM
    private void printReceipt(String method, double paid, double change) {

        try {

            File folder = new File("receipts");
            if (!folder.exists()) {
                folder.mkdir();
            }

            String fileName = "receipts/" + System.currentTimeMillis() + ".txt";

            FileWriter writer = new FileWriter(fileName);

            StringBuilder receipt = new StringBuilder();

            receipt.append("===== RECEIPT =====\n");
            receipt.append("Payment Method: ").append(method).append("\n\n");

            for (Product p : cartItems) {
                receipt.append(p).append("\n");
            }

            receipt.append("-------------------\n");
            receipt.append("TOTAL: $").append(getTotal()).append("\n");
            receipt.append("PAID: $").append(paid).append("\n");

            if (method.equals("Cash")) {
                receipt.append("CHANGE: $").append(change).append("\n");
            } else {
                receipt.append("CHANGE: N/A\n");
            }

            writer.write(receipt.toString());
            writer.close();

            System.out.println(receipt);

            cartItems.clear();

        } catch (Exception e) {
            System.out.println("Error writing receipt: " + e.getMessage());
        }
    }
}