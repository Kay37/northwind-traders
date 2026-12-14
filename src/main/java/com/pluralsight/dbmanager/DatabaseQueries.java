package com.pluralsight.dbmanager;

import com.pluralsight.models.Category;
import com.pluralsight.models.Customer;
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

    public static List<Customer> getCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = """
                        SELECT
                            ContactName
                           ,CompanyName
                           ,City
                           ,Country
                           ,Phone
                        FROM
                            customers
                        ORDER BY
                            Country
                """;

        try (
                Connection connection = ConnectionBuilder.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                customers.add(new Customer(
                        resultSet.getString("ContactName"), resultSet.getString("CompanyName"),
                        resultSet.getString("City"), resultSet.getString("Country"),
                        resultSet.getString("Phone")));
            }
        } catch (SQLException e) {
            System.out.println("Could not load customers: " + e.getMessage());
        }
        return customers;
    }

    public static List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = """
                            SELECT
                                CategoryID
                               ,CategoryName
                            FROM
                                categories
                            ORDER BY
                                CategoryID
                """;
        try (
                Connection connection = ConnectionBuilder.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                categories.add(new Category(
                        resultSet.getInt("CategoryID"), resultSet.getString("CategoryName")));
            }
        } catch (SQLException e) {
            System.out.println("Could not load categories: " + e.getMessage());
        }
        return categories;
    }

    public static List<Product> getProductsByCategory(int categoryID) {
        List<Product> productsByCategory = new ArrayList<>();
        String sql = """
                                SELECT
                                    ProductID
                                   ,ProductName
                                   ,UnitPrice
                                   ,UnitsInStock
                                FROM
                                    products
                                WHERE
                                    CategoryID = ?
                """;
        try (
                Connection connection = ConnectionBuilder.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, categoryID);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    productsByCategory.add(new Product(
                            resultSet.getInt("ProductID"), resultSet.getString("ProductName"),
                            resultSet.getBigDecimal("UnitPrice"), resultSet.getInt("UnitsInStock")));
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not load products: " + e.getMessage());
        }
        return productsByCategory;
    }

}
