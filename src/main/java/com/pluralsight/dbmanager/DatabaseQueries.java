package com.pluralsight.dbmanager;

import com.pluralsight.models.Product;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueries {

    public static List<String> getAllProductNames() {

        List<String> productNames = new ArrayList<>();
        String sql = """
                SELECT
                    ProductName
                FROM
                    products
                """;
        try (
                Connection connection = ConnectionBuilder.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                productNames.add(resultSet.getString("ProductName"));
            }
        } catch (SQLException e) {
            System.out.println("Could not load product names" + e.getMessage());
        }
        return productNames;
    }

    public static List<Product> getProducts() {

        List<Product> products = new ArrayList<>();
        String sql = """
                SELECT
                    ProductID
                   ,ProductName
                   ,UnitPrice
                   ,UnitsInStock
                FROM
                    products
                """;
        try (
                Connection connection = ConnectionBuilder.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
                ) {
            while (resultSet.next()) {
                products.add(new Product(
                        resultSet.getInt("ProductID"), resultSet.getString("ProductName"),
                        resultSet.getBigDecimal("UnitPrice"), resultSet.getInt("UnitsInStock")));
            }
        } catch (SQLException e) {
            System.out.println("Could not load products" + e.getMessage());
        }
        return products;
    }

}
