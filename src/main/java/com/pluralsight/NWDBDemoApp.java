package com.pluralsight;

import com.pluralsight.dbmanager.DatabaseQueries;
import com.pluralsight.models.Product;

import java.util.List;

public class NWDBDemoApp {

    public static void main(String[] args) {

        showProducts();
    }

    public static void showProducts() {

        System.out.printf("%-4s  %-35s  %8s  %5s%n", "Id", "Name", "Price", "Stock");
        System.out.printf("%-4s  %-35s  %8s  %5s%n", "----", "-".repeat(35), "--------", "-----");

        List<Product> products = DatabaseQueries.getProducts();

        products.forEach(product -> System.out.println(product));

    }
}
