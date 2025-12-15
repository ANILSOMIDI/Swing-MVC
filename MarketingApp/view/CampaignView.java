package view;

import model.Campaign;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CampaignView extends JFrame {
	public JTextField nameField = new JTextField(20);
	public JTextField audienceField = new JTextField(20);
	public JTextField budgetField = new JTextField(10);
	public JButton saveButton = new JButton("Save");
	public JButton updateButton = new JButton("Update");
	public JButton deleteButton = new JButton("Delete");
	
	public JTable campaignTable = new JTable();
	public JLabel countLabel = new JLabel("Total Campaigns: ");
	public JLabel budgetLabel = new JLabel("Total Budget: ");
	
	public CampaignView() {
		setTitle("Marketing Campaign Manager");
		setLayout(new BorderLayout());
		
		JPanel formPanel = new JPanel(new GridLayout(4, 2));
		formPanel.add(new JLabel("Campaign Name:"));
		formPanel.add(nameField);
		formPanel.add(new JLabel("Target Audience:"));
		formPanel.add(audienceField);
		formPanel.add(new JLabel("Budget:"));
		formPanel.add(budgetField);
		formPanel.add(saveButton);
		formPanel.add(updateButton);
		
		JPanel bottomPanel = new JPanel(new FlowLayout());
		bottomPanel.add(deleteButton);
		bottomPanel.add(countLabel);
		bottomPanel.add(budgetLabel);
		
		add(formPanel, BorderLayout.NORTH);
		add(new JScrollPane(campaignTable), BorderLayout.CENTER);
		add(bottomPanel, BorderLayout.SOUTH);
		
		setSize(600, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	
	public void setTableData(List<Campaign> campaigns) {
		String[] columns = {"ID", "Name", "Audience", "Budget"};
		Object[][] data = new Object[campaigns.size()][4];
		for (int i = 0; i < campaigns.size(); i++) {
			Campaign c = campaigns.get(i);
			data[i][0] = c.getId();
			data[i][1] = c.getName();
			data[i][2] = c.getTargetAudience();
			data[i][3] = c.getBudget();
		}
		campaignTable.setModel(new DefaultTableModel(data, columns));
	}
}