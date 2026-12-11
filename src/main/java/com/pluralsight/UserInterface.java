package com.pluralsight;

import com.pluralsight.models.Product;
import java.sql.SQLException;
import java.util.List;

public class UserInterface {

    public void start() throws SQLException {

        ProductDAO productDAO = new ProductDAO();

        try{
            List<Product> myFilms = productDAO.getProducts();
            myFilms.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }

    }
}
