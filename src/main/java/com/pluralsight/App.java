package com.pluralsight;

import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class App {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/northwind",
                "root",
                "yearup"
        );
        Statement s = c.createStatement();

        String q = """
                SELECT productName
                FROM northwind.products;
                """;

        ResultSet results = s.executeQuery(q);

        while(results.next()) {
            String productNane = results.getString("productName");

            System.out.println(productNane);
        }
        c.close();
    }

}
