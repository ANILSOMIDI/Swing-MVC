package dao;

import java.sql.*;
import java.util.*;
import model.StudentDetails;

public class StudentDAO {
	Connection conn;
	
	public StudentDAO() {
		try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "Anil@123");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	public List<StudentDetails> getAllDetails() {
		List<StudentDetails> list = new ArrayList<>();
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("SELECT * FROM students");
			while (rs.next()) {
				list.add(new StudentDetails (
					rs.getInt("rollNumber"),
					rs.getString("name"),
					rs.getString("age"),
					rs.getString("fatherName"),
					rs.getString("phoneNumber"),
					rs.getDouble("attedance"),
					rs.getBoolean("active")
				));
			} 
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public void insertDetails(StudentDetails sd) {
		try {
			PreparedStatement ps = conn.prepareStatement("INSERT INTO students (name, age, fatherName, phoneNumber, attedance, active) VALUES (?, ?, ?, ?, ?, ?)");
			ps.setString(1, sd.name);
			ps.setString(2, sd.age);
			ps.setString(3, sd.fatherName);
			ps.setString(4, sd.phoneNumber);
			ps.setDouble(5, sd.attedance);
			ps.setBoolean(6, sd.active);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void updateDetails(StudentDetails sd) {
		try {
			PreparedStatement ps = conn.prepareStatement("UPDATE students SET name=?, age=?, fatherName=?, phoneNumber=?, attedance=?, active=? WHERE rollNumber=?");
			ps.setString(1, sd.name);
			ps.setString(2, sd.age);
			ps.setString(3, sd.fatherName);
			ps.setString(4, sd.phoneNumber);
			ps.setDouble(5, sd.attedance);
			ps.setBoolean(6, sd.active);
			ps.setInt(7, sd.rollNumber);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void deleteDetails(int rollNumber) {
		try {
			PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE rollNumber=?");
			ps.setInt(1, rollNumber);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}