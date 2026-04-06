package com.codegnan.javaapp31032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class MainProgram {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter email address: ");
		String email = scanner.next();
		
		System.out.print("Enter password: ");
		String pass = scanner.next();
		
		
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");
		
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306", username, password);
			dbStmt = dbConn.createStatement();
			
			String sql1 = "USE cdg_hyd_jfs_050";
			
			dbStmt.executeUpdate(sql1);
			
			String sql2 = "SELECT first_name, last_name FROM employee WHERE email_address = '";
				sql2 += email + "' AND login_password = '" + pass + "'";
			
			/* // Example SQL Injection input:
			Email: anything
			Password: ' OR '1'='1

			This will make the query become:
			
			SELECT first_name, last_name FROM employee
			WHERE email_address = 'anything'
			AND login_password = '' OR '1'='1'
			
			Because '1'='1' is always true,
			the WHERE condition becomes TRUE,
			and attacker can bypass authentication.
			*/
				
			dbResultSet = dbStmt.executeQuery(sql2);
			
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