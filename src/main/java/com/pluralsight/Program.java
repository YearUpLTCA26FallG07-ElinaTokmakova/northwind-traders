package com.pluralsight;

import com.pluralsight.data.CustomerDAO;
import com.pluralsight.data.DataManager;
import com.pluralsight.data.ProductDAO;
import com.pluralsight.models.Product;
import com.pluralsight.ui.UserInterface;

import java.sql.SQLException;

public class Program {
    public static void main(String[] args) throws SQLException {

        DataManager dataManager = new DataManager();
        ProductDAO productDAO = new ProductDAO(dataManager);
        CustomerDAO customerDAO = new CustomerDAO(dataManager);
        UserInterface ui = new UserInterface(productDAO, customerDAO);

        ui.start();

    }
}
