package com.Dimple.Data;

import java.sql.*;

public class Database {

   private static final String URL =
"jdbc:mysql://localhost:3306/music?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    private static final String PASS = "root123";  

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
