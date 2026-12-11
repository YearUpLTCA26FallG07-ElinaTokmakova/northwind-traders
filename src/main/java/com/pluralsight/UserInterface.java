package com.pluralsight;

import com.pluralsight.models.Product;
import java.sql.SQLException;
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
            displayProducts();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }
    }

    /**
     * Prints table header and product id, name, price and units in stock
     */
    public void displayProducts() {
        System.out.printf("""
                %4s | %-40s | %20s | %5s
                """, "Id", "Name", "Price", "Stock");
        System.out.printf("""
                ----- ------------------------------------------ ---------------------- ------
                """, "Id", "Name", "Price", "Stock");
        northwindProducts.forEach(System.out::println);
    }
}
