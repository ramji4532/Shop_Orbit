package com.shop_orbit.utility;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	 private static final String URL = "jdbc:mysql://gateway01.ap-northeast-1.prod.aws.tidbcloud.com:4000/shop_orbit?sslMode=VERIFY_IDENTITY";
	    private static final String USER = "37hte7eUSAgs2Ni.root";
	    private static final String PASSWORD = "Zl1mnmhGoL8ij0lo";


    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}