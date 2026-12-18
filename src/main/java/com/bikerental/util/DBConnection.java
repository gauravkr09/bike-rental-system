package com.bikerental.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public final class DBConnection {
    private static Properties properties = new Properties();
    static {
        try {
            InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
            if (in == null) throw new IllegalStateException("db.properties missing. Copy db.properties.example to db.properties.");
            properties.load(in); in.close();
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) { throw new ExceptionInInitializerError(e); }
    }
    private DBConnection() {}
    public static Connection getConnection() throws java.sql.SQLException {
        return DriverManager.getConnection(properties.getProperty("db.url"), properties.getProperty("db.username"), properties.getProperty("db.password"));
    }
}