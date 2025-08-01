package com.inventory1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        Scanner sc = new Scanner(System.in);
        manager.loadProducts();

        while (true) {
            System.out.println("\n1. Add\n2. View\n3. Update\n4. Delete\n5. Exit");
            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Category, Quantity, Price: ");
                    String id = sc.next();
                    String name = sc.next();
                    String category = sc.next();
                    int qty = sc.nextInt();
                    double price = sc.nextDouble();
                    manager.addProduct(new Product(id, name, category, qty, price));
                    break;
                case 2:
                    manager.viewAllProducts();
                    break;
                case 3:
                    System.out.print("Enter Product ID to update: ");
                    String uid = sc.next();
                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();
                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();
                    manager.updateProduct(uid, newQty, newPrice);
                    break;
                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    String did = sc.next();
                    manager.removeProduct(did);
                    break;
                case 5:
                    manager.saveProducts();
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
