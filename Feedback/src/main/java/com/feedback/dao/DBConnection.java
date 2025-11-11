package com.feedback.dao;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection connection = null;

    public static Connection getConnection() {
        try {
        	  Class.forName("com.mysql.cj.jdbc.Driver");
            if (connection == null || connection.isClosed()) {
           
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/feedback_db",
                        "root",     
                        "2002"    
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}

