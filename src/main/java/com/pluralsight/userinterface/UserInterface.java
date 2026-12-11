package com.pluralsight.userinterface;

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
                    1)Display All Products
                    2)Display All Suppliers
                    3)Display a product by ID
                    0)Exit the thang
                    
                    Choice: 
                    """, 0, 3);
            switch (userChoice) {
//                case 1 -> displayAllProducts(connection);
//                case 2 -> displayAllSuppliers(connection);
//                case 3 -> displayProductById(connection);
                case 0 -> {
                    System.out.println("Thang exited");
                    System.exit(0);
                }
            }

        }


    }

}
