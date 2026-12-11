package com.pluralsight.ui;

import com.pluralsight.data.CustomerDAO;
import com.pluralsight.data.ProductDAO;
import com.pluralsight.models.Customer;
import com.pluralsight.models.Product;

import java.util.List;

public class UserInterface {
    private ProductDAO productDAO;
    private CustomerDAO customerDAO;
    private List<Product> products;
    private List<Customer> customers;

    public UserInterface(ProductDAO productDAO, CustomerDAO customerDAO) {
        this.productDAO = productDAO;
        this.customerDAO = customerDAO;
    }

    /**
     * Loads products from database on program start
     */
    private void init() {
        try{
            products = productDAO.getProducts();
        } catch (Exception e) {
            System.out.println("There was an error while loading products: " + e.getMessage());
        }
        try{
            customers = customerDAO.getCustomers();
        } catch (Exception e) {
            System.out.println("There was an error while loading customers: " + e.getMessage());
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
     * Prints products table header and product id, name, price and units in stock
     */
    public void displayAllProducts() {
        System.out.printf("""
                \n%4s | %-40s | %20s | %5s
                """, "Id", "Name", "Price", "Stock");
        System.out.printf("""
                ----- ------------------------------------------ ---------------------- ------
                """);

        if (products != null) {
            products.forEach(System.out::println);
        } else {
            System.out.println("No products found.");
        }
    }

    /**
     * Prints customers table header and contact, company, city, country, and phone
     */
    public void displayAllCustomers() {
        System.out.printf("""
                \n%-30s | %-40s | %-15s | %-15s | %-20s
                """, "Contact name", "Company name", "City", "Country", "Phone");
        System.out.println("------------------------------- " +
                "------------------------------------------ " +
                "----------------- " +
                "----------------- " +
                "--------------------- ");

        if (customers != null) {
            customers.forEach(System.out::println);
        } else {
            System.out.println("No customers found.");
        }
    }
}
