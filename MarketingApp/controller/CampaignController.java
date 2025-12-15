package controller;

import model.Campaign;
import model.CampaignDAO;
import view.CampaignView;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class CampaignController {
    private CampaignView view;
    private CampaignDAO dao;

    public CampaignController(CampaignView view, CampaignDAO dao) {
        this.view = view;
        this.dao = dao;

        refreshTableAndStats();

        view.saveButton.addActionListener(e -> {
            Campaign c = new Campaign();
            c.setName(view.nameField.getText());
            c.setTargetAudience(view.audienceField.getText());
            try {
                c.setBudget(Double.parseDouble(view.budgetField.getText()));
                dao.addCampaign(c);
                JOptionPane.showMessageDialog(view, "Campaign saved!");
                refreshTableAndStats();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
            }
        });

        view.updateButton.addActionListener(e -> {
            int row = view.campaignTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(view, "Select a campaign to update.");
                return;
            }
            Campaign c = new Campaign();
            c.setId((int) view.campaignTable.getValueAt(row, 0));
            c.setName(view.nameField.getText());
            c.setTargetAudience(view.audienceField.getText());
            try {
                c.setBudget(Double.parseDouble(view.budgetField.getText()));
                dao.updateCampaign(c);
                JOptionPane.showMessageDialog(view, "Campaign updated!");
                refreshTableAndStats();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
            }
        });

        view.deleteButton.addActionListener(e -> {
            int row = view.campaignTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(view, "Select a campaign to delete.");
                return;
            }
            int id = (int) view.campaignTable.getValueAt(row, 0);
            try {
                dao.deleteCampaign(id);
                JOptionPane.showMessageDialog(view, "Campaign deleted!");
                refreshTableAndStats();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
            }
        });

        view.campaignTable.getSelectionModel().addListSelectionListener(e -> {
            int row = view.campaignTable.getSelectedRow();
            if (row != -1) {
                view.nameField.setText(view.campaignTable.getValueAt(row, 1).toString());
                view.audienceField.setText(view.campaignTable.getValueAt(row, 2).toString());
                view.budgetField.setText(view.campaignTable.getValueAt(row, 3).toString());
            }
        });
    }

    private void refreshTableAndStats() {
        try {
            List<Campaign> campaigns = dao.getAllCampaigns();
            view.setTableData(campaigns);
            view.countLabel.setText("Total Campaigns: " + dao.getCampaignCount());
            view.budgetLabel.setText("Total Budget: ₹" + dao.getTotalBudget());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error loading data: " + ex.getMessage());
        }
    }
}