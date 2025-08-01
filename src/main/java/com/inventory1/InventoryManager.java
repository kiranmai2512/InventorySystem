package com.inventory1;

import java.io.*;
import java.util.*;

public class InventoryManager {
    private List<Product> products = new ArrayList<>();
    private final String fileName = "products.txt";

    public void loadProducts() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                products.add(Product.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }

    public void saveProducts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Product p : products) {
                writer.write(p.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save products.");
        }
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void updateProduct(String id, int newQty, double newPrice) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.setQuantity(newQty);
                p.setPrice(newPrice);
                return;
            }
        }
        System.out.println("Product not found.");
    }

    public void removeProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public void viewAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
