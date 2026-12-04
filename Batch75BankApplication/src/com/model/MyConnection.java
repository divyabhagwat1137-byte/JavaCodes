package com.model;


	import java.sql.Connection;
	import java.sql.DriverManager;

	public class MyConnection {

	    public static Connection getConnection() {

	        Connection connection = null;

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            connection = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/studentf?useSSL=false",
	                    "root",
	                    "root");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return connection;
	    }
	}


