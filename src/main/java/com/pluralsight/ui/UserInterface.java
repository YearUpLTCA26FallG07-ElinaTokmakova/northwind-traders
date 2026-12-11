package com.pluralsight.ui;

import com.pluralsight.ProductDAO;
import com.pluralsight.models.Product;

import java.util.List;

public class UserInterface {
    private ProductDAO productDAO = new ProductDAO();
    private List<Product> northwindProducts;

    /**
     * Loads products from database on program start
     */
    private void init() {
        try{
            northwindProducts = productDAO.getProducts();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }
    }
    public void start() {
        try {
            init();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }

        int input;

        do {
            input = Console.promptForInt("""
                    \nWhat do you want to do?
                     1) Display all products
                     2) Display all customers
                     0) Exit
                    Select an option: """);
            switch (input) {
                case 1 -> displayAllProducts();
                case 2 -> displayAllCustomers();
                case 0 -> System.out.println("\nGoodbye.");
            }
        } while (input != 0);
    }

    /**
     * Prints table header and product id, name, price and units in stock
     */
    public void displayAllProducts() {
        System.out.printf("""
                \n%4s | %-40s | %20s | %5s
                """, "Id", "Name", "Price", "Stock");
        System.out.printf("""
                ----- ------------------------------------------ ---------------------- ------
                """, "Id", "Name", "Price", "Stock");
        northwindProducts.forEach(System.out::println);
    }

    public void displayAllCustomers() {

    }
}
