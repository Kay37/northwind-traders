package com.pluralsight.dbmanager;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.commons.dbcp2.BasicDataSource;

public class ConnectionBuilder {

    public static Connection getConnection() throws SQLException {

        BasicDataSource dataSource = BasicDataSourceBuilder.createDataSource();

        Connection connection = dataSource.getConnection();

        return connection;


    }
}
