package com.jobportal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to handle database connections using JDBC.
 * Uses the Singleton pattern to ensure only one connection pool/manager is used,
 * although here we provide a simple reusable static connection method.
 */
public class DatabaseConnection {
    // Database credentials and URL
    private static final String URL = "jdbc:mysql://localhost:3306/job_portal?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // Default WAMP user
    private static final String PASSWORD = ""; // Default WAMP password (empty)

    /**
     * Establishes and returns a connection to the database.
     * 
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        Connection connection = null;
        try {
            // Explicitly load the MySQL JDBC driver (Optional in newer JDBC versions, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connection established successfully!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Ensure the dependency is added.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database. Please check credentials and ensure MySQL is running.");
            throw e; // Rethrow to let the caller handle it appropriately
        }
        
        return connection;
    }
    
    /**
     * Utility method to close connection safely.
     * 
     * @param connection The Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error while closing the database connection.");
                e.printStackTrace();
            }
        }
    }
}
