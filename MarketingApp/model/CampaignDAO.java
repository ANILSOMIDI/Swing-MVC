package model;

import util.DBConnection;
import java.sql.*;
import java.util.*;

public class CampaignDAO {
	private Connection conn;
	
	public CampaignDAO() {
		conn = DBConnection.getConnection();
		if (conn == null) {
			throw new IllegalStateException(" X Database Connection Failed. check DBConnection setup.");
		}
	}
	
	public void addCampaign(Campaign c ) throws SQLException {
		String sql = "INSERT INTO campaigns (name, target_audience, budget) VALUES (?, ?, ?)";
		try (PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, c.getName());
			stmt.setString(2, c.getTargetAudience());
			stmt.setDouble(3, c.getBudget());
			stmt.executeUpdate();
			System.out.println("Campaign added: " + c.getName());
		}
	}
	
	public List<Campaign> getAllCampaigns() throws SQLException {
		List<Campaign> campaigns = new ArrayList<>();
		String sql = "SELECT * FROM campaigns";
		try (Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				Campaign c =new Campaign();
				c.setId(rs.getInt("id"));
				c.setName(rs.getString("name"));
				c.setTargetAudience(rs.getString("target_audience"));
				c.setBudget(rs.getDouble("budget"));
				campaigns.add(c);
			}
		}
		return campaigns;
	}
	
	public void updateCampaign (Campaign c) throws SQLException {
		String sql = "UPDATE campaigns SET name=?, target_audience=?, budget=? WHERE id=?";
		try (PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, c.getName());
			stmt.setString(2, c.getTargetAudience());
			stmt.setDouble(3, c.getBudget());
			stmt.setInt(4, c.getId());
			stmt.executeUpdate();
			System.out.println("Campaign Updated: ID " + c.getId());
		}
	}
	
	public void deleteCampaign (int id) throws SQLException {
		String sql = "DELETE FROM campaigns WHERE id=?";
		try (PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();
			System.out.println("Campaign deleted: ID " + id);
		}
	}
	
	public int getCampaignCount() throws SQLException {
		String sql = "SELECT COUNT(*) FROM campaigns";
		try (Statement stmt = conn.createStatement(); 
			ResultSet rs = stmt.executeQuery(sql)) {
			rs.next();
			return rs.getInt(1);
		}
	}
	
	public double getTotalBudget() throws SQLException {
		String sql = "SELECT SUM(budget) FROM campaigns";
		try (Statement stmt = conn.createStatement(); 
			ResultSet rs = stmt.executeQuery(sql)) {
			rs.next();
			return rs.getDouble(1);
		}
	}
}