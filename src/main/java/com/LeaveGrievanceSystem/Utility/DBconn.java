package com.LeaveGrievanceSystem.Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconn {

	Connection conn = null;

	public Connection getConnection() {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/leave_management", "root", "Yal1589-T");
			
		} catch (SQLException e) {
			System.out.println("Database connection failed");
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			System.out.println("Driver class not found");
			e.printStackTrace();
		}

		return conn;
	}

}
