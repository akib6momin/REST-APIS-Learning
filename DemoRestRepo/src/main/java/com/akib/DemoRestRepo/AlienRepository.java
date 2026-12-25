package com.akib.DemoRestRepo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlienRepository {
	
	Connection con;
	JdbcUtil util;
	Statement stmt;
	PreparedStatement pstmt;
	
	public AlienRepository() {
		
		util = new JdbcUtil();
		
		con = util.getConnection();
		
	}
	
	public List<Alien> getAliensFromRepo(){
		List<Alien> aliens = new ArrayList<>();
		
		stmt = util.getStatement(con);
		
		String sql = "select * from alien";
		
		try {
			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()) {
				Alien a = new Alien();
				a.setId(rs.getInt(1));
				a.setName(rs.getString(2));
				a.setPoints(rs.getInt(3));
				
				aliens.add(a);
			}
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return aliens;
		
	}
	
	public Alien getAlienByID(int id) {
		stmt = util.getStatement(con);
		
		String sql = "select * from alien where id = "+id;
		Alien a = new Alien();
		
		try {
			ResultSet rs = stmt.executeQuery(sql);
			if(rs.next()) {
			
				a.setId(rs.getInt(1));
				a.setName(rs.getString(2));
				a.setPoints(rs.getInt(3));
			}
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return a;
	}
	
	public void addAlien(Alien a) {
		String sql = "insert into alien(id, name, points) values(?,?,?)";
		pstmt = util.getPreparedStatement(con, sql);
		
		try {
			pstmt.setInt(1, a.getId());
			pstmt.setString(2, a.getName());
			pstmt.setInt(3, a.getPoints());
			
			pstmt.execute();
		} catch (SQLException e) {
			System.out.println(e);
		}
	}
	
	public void update(Alien a) {
		String sql = "update alien set name=?, points=? where id=?";
		pstmt = util.getPreparedStatement(con, sql);
		try {
	
			pstmt.setString(1, a.getName());
			pstmt.setInt(2, a.getPoints());
			pstmt.setInt(3, a.getId());
			
			pstmt.execute();
		} catch (SQLException e) {
			System.out.println(e);
		}
	}
	
	public void delete(int id) {
		String query = "delete from alien where id=?";
		pstmt = util.getPreparedStatement(con, query);
		
		try {
			pstmt.setInt(1, id);
			
			pstmt.executeUpdate();
			
		} catch (SQLException e) {
			System.out.println(e);
		}
	}
}
