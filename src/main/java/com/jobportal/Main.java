package com.jobportal;

import com.jobportal.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing Database Connection...");
        
        try {
            // Attempt to get the database connection
            Connection conn = DatabaseConnection.getConnection();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("SUCCESS: Connected to the MySQL database!");
                
                // Always close the connection when done testing
                DatabaseConnection.closeConnection(conn);
            } else {
                System.out.println("FAILURE: Connection is null or closed.");
            }
            
        } catch (SQLException e) {
            System.err.println("TEST FAILED: Could not connect to the database.");
            e.printStackTrace();
        }
    }
}
