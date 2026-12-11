package com.pluralsight.dbmanager;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class DatabaseQueries {

    public static ArrayList<String> getAllProductNames() {

        ArrayList<String> productNames = new ArrayList<>();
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

}
