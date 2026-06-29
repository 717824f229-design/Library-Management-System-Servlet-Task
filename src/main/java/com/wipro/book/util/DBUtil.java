package com.wipro.book.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {
    private static Connection connection = null;
    public static Connection getDBConnection() {
        try {
            if(connection == null) {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                String url = "jdbc:oracle:thin:@localhost:1521:XE";
                connection = DriverManager.getConnection(
                        url,
                        "system",
                        "kavya"
                );
                connection.setAutoCommit(false);
                System.out.println("DATABASE CONNECTED");
            }
        } catch(Exception e) {
            e.printStackTrace();
            connection = null;
        }

        return connection;
    }
}