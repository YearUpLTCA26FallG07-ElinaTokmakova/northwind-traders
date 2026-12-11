package com.pluralsight;

import com.pluralsight.models.Product;
import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<Product> getProducts() throws SQLException {
        String sqlAllProducts = """
                
                SELECT
                productId,
                productName,
                supplierId,
                categoryId,
                quantityPerUnit,
                unitPrice,
                unitsInStock,
                unitsOnOrder,
                reorderLevel,
                discontinued
                
                FROM northwind.products;""";

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        basicDataSource.setUsername("user1");
        basicDataSource.setPassword("temppass1");

        List<Product> products = null;
        try(Connection connection = basicDataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sqlAllProducts);
            ResultSet resultSet = statement.executeQuery()) {

            products = new ArrayList<>();

            while(resultSet.next()) {
                int productId = resultSet.getInt(1);
                String productName = resultSet.getString(2);
                int supplierId = resultSet.getInt(3);
                int categoryId = resultSet.getInt(4);
                String quantityPerUnit = resultSet.getString(5);
                BigDecimal unitPrice = resultSet.getBigDecimal(6);
                int unitsInStock = resultSet.getInt(7);
                int unitsOnOrder = resultSet.getInt(8);
                int reorderLevel = resultSet.getInt(9);
                boolean discontinued = resultSet.getBoolean(10);

                Product product = new Product(
                        productId, productName, supplierId, categoryId, quantityPerUnit,
                        unitPrice, unitsInStock, unitsOnOrder, reorderLevel, discontinued);

                products.add(product);
            }
        }
        return products;
    }
}
