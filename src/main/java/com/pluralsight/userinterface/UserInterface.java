package com.pluralsight.userinterface;

import com.pluralsight.dbmanager.DatabaseQueries;
import com.pluralsight.models.Category;
import com.pluralsight.models.Customer;
import com.pluralsight.models.Product;

import java.util.List;

public class UserInterface {

    public UserInterface() {
    }

    public void display() {
        init();
        mainScreen();
    }

    public void init() {
        System.out.println("Welcome to the SQL through Java UI!");
    }

    public void mainScreen() {

        boolean mainScreenRunning = true;

        while (mainScreenRunning) {

            int userChoice = InputToolbox.promptInt("""
                    What do you want to do?
                    1) Display All Products
                    2) Display All Customers
                    3) Display All Categories
                    0) Exit the thang
                    
                    Choice:""", 0, 3);
            switch (userChoice) {
                case 1:
                    displayAllProducts();
                    System.out.println();
                    break;
                case 2:
                    displayAllCustomers();
                    System.out.println();
                    break;
                case 3:
                    displayAllCategories();
                    System.out.println();
                    break;
                case 0:
                    System.out.println("Thang exited");
                    System.exit(0);
            }

        }


    }

    public void displayAllProducts() {
        System.out.printf("%-4s  %-35s  %8s  %5s%n", "Id", "Name", "Price", "Stock");
        System.out.printf("%-4s  %-35s  %8s  %5s%n", "----", "-".repeat(35), "--------", "-----");

        List<Product> products = DatabaseQueries.getProducts();

        products.forEach(product -> System.out.println(product));
    }

    public void displayAllCustomers() {
        System.out.printf("%-30s  %-40s  %-15s  %-12s  %s%n", "Contact", "Company", "City", "Country", "Phone");
        System.out.printf("%-30s  %-40s  %-15s  %-12s  %s%n", "-".repeat(30), "-".repeat(40),
                "-".repeat(15), "-".repeat(12), "-".repeat(15));
        List<Customer> customers = DatabaseQueries.getCustomers();
        customers.forEach(customer -> System.out.println(customer));
    }

    public void displayAllCategories() {
        System.out.printf("%-4s  %s%n", "Id", "Name");
        System.out.printf("%-4s  %s%n", "----", "-".repeat(15));
        List<Category> categories = DatabaseQueries.getCategories();
        categories.forEach(category -> System.out.println(category));
        int categoryId = InputToolbox.promptInt("Enter a category ID: ", 1);
        List<Product> products = DatabaseQueries.getProductsByCategory(categoryId);
        if (products.isEmpty()) {
            System.out.println("No products found in that category.");
        } else {
            System.out.printf("%-4s  %-35s  %8s  %5s%n", "Id", "Name", "Price", "Stock");
            System.out.printf("%-4s  %-35s  %8s  %5s%n", "----", "-".repeat(35), "--------", "-----");
            products.forEach(product -> System.out.println(product));
            System.out.println();
        }

    }
}
