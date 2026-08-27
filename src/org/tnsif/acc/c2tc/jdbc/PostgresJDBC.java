package org.tnsif.acc.c2tc.jdbc;


import java.sql.Connection;//Represents a connection to the database.
import java.sql.DriverManager;//Manages JDBC drivers and establishes connections.
import java.sql.SQLException;//Handles SQL-related exceptions (errors) that occur during database operations.

public class PostgresJDBC { // This class contains the main method and the logic to connect to the PostgreSQL database.

	public static void main(String[] args) {
		// PostgreSQL 17 is running on port 5433 (where password "Gagan@7353" is valid)
		// PostgreSQL 18 is running on port 5432
		    String jdbcUrl = "jdbc:postgresql://localhost:5433/postgres";
	        String username = "postgres";//The PostgreSQL username, in this case, postgres
	        String password = "Gagan@7353";//The password for the PostgreSQL user (root in this case).

//try-with-resources: This ensures the Connection object (conn) is automatically closed after usage, which is good for resource management.
	        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password)) {

	            if (conn != null) {
	                System.out.println("Connected to the database!");
	            } else {
	                System.out.println("Failed to make connection!");
	            }

	        } catch (SQLException e) {
	            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

}