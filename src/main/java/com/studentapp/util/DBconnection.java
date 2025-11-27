package com.studentapp.util;

import java.sql.*;

public class DBconnection {
    private static final String url = "jdbc:mysql://localhost:3306/student_management";
    private static final String userName = "root";
    private static final String passWord = "yourpassword"; // enter your password

    public static Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(url, userName, passWord); 

        } 
        catch (Exception e) {
            System.out.println("DB not created");
            e.printStackTrace();
        }
        return con;
    }
}
