package com.akib.DemoRestRepo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {
	
	Connection con = null;
	Statement stmt = null;
	PreparedStatement pstmt = null;
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}
	}
	
	public Connection getConnection() {
		
		try {
			
			String url = "jdbc:mysql://localhost:3306/restdb";
			String user = "root";
			String pass = "Akib@123";
			con = DriverManager.getConnection(url, user, pass);
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return con;
	}
	
	public Statement getStatement(Connection con) {
		try {
			stmt = con.createStatement();
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return stmt;
	}
	
	public PreparedStatement getPreparedStatement(Connection con, String sql) {
		try {
			pstmt = con.prepareStatement(sql);
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return pstmt;
	}
}
