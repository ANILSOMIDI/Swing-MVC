package model;

public class StudentDetails {
	public int rollNumber;
	public String name;
	public String age;
	public String fatherName;
	public String phoneNumber;
	public double attedance;
	public boolean active;
	
	public StudentDetails(int rollNumber, String name, String age, String fatherName, String phoneNumber, double attedance, boolean active) {
		this.rollNumber = rollNumber;
		this.name = name;
		this.age = age;
		this.fatherName = fatherName;
		this.phoneNumber = phoneNumber;
		this.attedance = attedance;
		this.active = active;
	}
}