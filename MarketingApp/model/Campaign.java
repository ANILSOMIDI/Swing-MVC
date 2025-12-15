package model;

public class Campaign {
	private int id;
	private String name;
	private String targetAudience;
	private double budget;
	
	// Getters and setters
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	
	public String getTargetAudience() { return targetAudience; }
	public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }
	
	public double getBudget() { return budget; }
	public void setBudget(double budget) { this.budget = budget; }
}