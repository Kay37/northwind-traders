package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;
import javax.sound.midi.Soundbank;
import java.sql.*;
import java.util.Scanner;

public class NWDBDemoApp {

    public static void main(String[] args) {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");


    }

}
