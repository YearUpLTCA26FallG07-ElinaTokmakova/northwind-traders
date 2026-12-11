package com.pluralsight.data;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DataManager {
    private BasicDataSource dataSource;
    private Connection connection;

    public Connection getConnection() {
        try {
            if (dataSource == null || dataSource.isClosed()) {
                dataSource = new BasicDataSource();
                dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
                dataSource.setUsername("user1");
                dataSource.setPassword("temppass1");
            }
            return dataSource.getConnection();
        } catch (Exception e) {
            System.out.println("There was an error: " + e.getMessage());
        }
        return null;
    }

    public BasicDataSource getDataSource() {
        return dataSource;
    }

    public void setDataSource(BasicDataSource dataSource) {
        this.dataSource = dataSource;
    }
}
