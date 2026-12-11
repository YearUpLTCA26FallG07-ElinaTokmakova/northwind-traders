package com.pluralsight.data;

import com.pluralsight.models.Customer;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    private DataManager dataManager;

    public CustomerDAO(DataManager dataManager) {
        this.dataManager = dataManager;
    }


    public DataManager getDataManager() {
        return dataManager;
    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public List<Customer> getCustomers() throws SQLException {
        String sqlAllCustomers = """
         
                SELECT
                contactName,
                companyName,
                city,
                country,
                phone
                
                FROM northwind.customers;""";

        List<Customer> customers = null;
        try(Connection connection = dataManager.getConnection();
            PreparedStatement statement = connection.prepareStatement(sqlAllCustomers);
            ResultSet resultSet = statement.executeQuery()) {

            customers = new ArrayList<>();

            while(resultSet.next()) {
                String contactName = resultSet.getString(3);
                String companyName = resultSet.getString(2);
                String city = resultSet.getString(6);
                String country = resultSet.getString(9);
                String phone = resultSet.getString(10);

                Customer customer = new Customer(contactName, companyName, city, country, phone);

                customers.add(customer);
            }
        }
        return customers;
    }
}
