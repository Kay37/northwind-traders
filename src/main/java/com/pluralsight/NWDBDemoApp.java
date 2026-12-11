package com.pluralsight;

import com.pluralsight.dbmanager.DatabaseQueries;

import java.util.List;

public class NWDBDemoApp {

    public static void main(String[] args) {

        setupDb();
    }

    public static void setupDb() {

        List<String> productNames = DatabaseQueries.getAllProductNames();

        productNames.forEach(System.out::println);

    }
}
