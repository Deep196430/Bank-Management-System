package Bank.Management.System;

import java.sql.*;

public class Connn {
    Connection connection;
    public Statement statement;

    public Connn() {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connection (change db name, username, password as needed)
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BankManagementSystem", // your database name
                    "root",                                            // your MySQL username
                    "300702"                                     // your MySQL password
            );

            // Create statement
            statement = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
