package com.sms;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
       public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/sms";
        String username = "root";
        String password = "YOUR_PASSWORD";

        try {

            Connection con =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            return con;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}
