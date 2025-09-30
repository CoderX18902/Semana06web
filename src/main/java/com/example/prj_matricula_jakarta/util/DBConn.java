package com.example.prj_matricula_jakarta.util;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
    private static final String URL = "jdbc:mysql://localhost:3306/bd_matricula";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() {
        Connection cn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cn;
    }
}