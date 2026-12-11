package com.pluralsight.dbmanager;

import org.apache.commons.dbcp2.BasicDataSource;

public class BasicDataSourceBuilder {

    public static BasicDataSource createDataSource() {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(System.getenv("DB_USERNAME"));
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        return dataSource;
    }

}
