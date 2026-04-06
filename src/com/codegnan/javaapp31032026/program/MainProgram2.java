package com.codegnan.javaapp31032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class MainProgram2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter email address: ");
		String email = scanner.next();
		
		System.out.print("Enter password: ");
		String pass = scanner.next();
		
		
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");
		
		Connection dbConn = null;
		PreparedStatement dbStmt = null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", username, password);
			
			String sql = "SELECT first_name, last_name FROM employee WHERE email_address = ? AND login_password = ?";
		
			dbStmt = dbConn.prepareStatement(sql);
			
			dbStmt.setString(1, email);
			dbStmt.setString(2, pass);
			
			dbResultSet = dbStmt.executeQuery();
			
			if (dbResultSet.next()) {
				
				String firstName = dbResultSet.getString("first_name");
				String lastName = dbResultSet.getString("last_name");
				
				System.out.println("Welcome " + firstName + " " + lastName);
			} else {
				System.out.println("Invalid Access.");
			}
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
		
		try {
			if(dbResultSet != null) {
				dbResultSet.close();
			}
			
			if(dbStmt != null) {
				dbStmt.close();
			}
			
			if(dbConn != null) {
				dbConn.close();
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		scanner.close();
	}
}