package ui;

import model.StudentDetails;
import dao.StudentDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentApp extends JFrame {
    StudentDAO dao = new StudentDAO();
    List<StudentDetails> students = new ArrayList<>();
    DefaultTableModel model;
    TableRowSorter<DefaultTableModel> sorter;
    JTable table;
    JTextField nameField, ageField, fatherNameField, phoneNumberField, attedanceField, searchField;
    JComboBox<String> sortColumnBox, sortOrderBox;
    JCheckBox activeBox;
    JButton addBtn, updateBtn, deleteBtn, searchBtn;
    int selectedId = -1;

    public StudentApp() {
        setTitle("Student Details Management");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Student Information"));

        nameField = new JTextField();
        ageField = new JTextField();
        fatherNameField = new JTextField();
        phoneNumberField = new JTextField();
        attedanceField = new JTextField();
        activeBox = new JCheckBox("Active");

        form.add(new JLabel("Name:")); form.add(nameField);
        form.add(new JLabel("Age:")); form.add(ageField);
        form.add(new JLabel("Father Name:")); form.add(fatherNameField);
        form.add(new JLabel("Phone Number:")); form.add(phoneNumberField);
        form.add(new JLabel("Attendance (%):")); form.add(attedanceField);
        form.add(new JLabel("Status:")); form.add(activeBox);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{
            "Roll Number", "Name", "Age", "Father Name", "Phone Number", "Attendance", "Active"
        }, 0);
        table = new JTable(model);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel controls = new JPanel();
        addBtn = new JButton("Add");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        searchField = new JTextField(15);
        searchBtn = new JButton("Search");
        sortColumnBox = new JComboBox<>(new String[]{"Name", "Age", "Father Name", "Phone Number"});
        sortOrderBox = new JComboBox<>(new String[]{"Ascending", "Descending"});

        controls.add(addBtn); controls.add(updateBtn); controls.add(deleteBtn);
        controls.add(new JLabel("Search by Name:")); controls.add(searchField); controls.add(searchBtn);
        controls.add(new JLabel("Sort By:")); controls.add(sortColumnBox);
        controls.add(new JLabel("Order:")); controls.add(sortOrderBox);

        add(controls, BorderLayout.SOUTH);

        loadTable();

        addBtn.addActionListener(e -> {
            if (nameField.getText().trim().isEmpty() || ageField.getText().trim().isEmpty()
                    || fatherNameField.getText().trim().isEmpty() || phoneNumberField.getText().trim().isEmpty()
                    || attedanceField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            try {
                double attendance = Double.parseDouble(attedanceField.getText());
                StudentDetails sd = new StudentDetails(0, nameField.getText(), ageField.getText(),
                        fatherNameField.getText(), phoneNumberField.getText(), attendance, activeBox.isSelected());
                dao.insertDetails(sd);
                loadTable();
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Attendance must be a number.");
            }
        });

        updateBtn.addActionListener(e -> {
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to update.");
                return;
            }

            try {
                double attendance = Double.parseDouble(attedanceField.getText());
                StudentDetails sd = new StudentDetails(selectedId, nameField.getText(), ageField.getText(),
                        fatherNameField.getText(), phoneNumberField.getText(), attendance, activeBox.isSelected());
                dao.updateDetails(sd);
                loadTable();
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Attendance must be a number.");
            }
        });

        deleteBtn.addActionListener(e -> {
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to delete.");
                return;
            }
            dao.deleteDetails(selectedId);
            loadTable();
            clearForm();
        });

        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText().trim().toLowerCase();
            List<StudentDetails> filtered = students.stream()
                    .filter(sd -> sd.name.toLowerCase().contains(keyword))
                    .collect(Collectors.toList());
            updateTable(filtered);
        });

        sortColumnBox.addActionListener(e -> applySort());
        sortOrderBox.addActionListener(e -> applySort());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    int modelRow = table.convertRowIndexToModel(row);
                    selectedId = Integer.parseInt(model.getValueAt(modelRow, 0).toString());
                    nameField.setText(model.getValueAt(modelRow, 1).toString());
                    ageField.setText(model.getValueAt(modelRow, 2).toString());
                    fatherNameField.setText(model.getValueAt(modelRow, 3).toString());
                    phoneNumberField.setText(model.getValueAt(modelRow, 4).toString());
                    attedanceField.setText(model.getValueAt(modelRow, 5).toString());
                    activeBox.setSelected((boolean) model.getValueAt(modelRow, 6));
                }
            }
        });

        setVisible(true);
    }

    void loadTable() {
        students = dao.getAllDetails();
        updateTable(students);
    }

    void updateTable(List<StudentDetails> list) {
        model.setRowCount(0);
        for (StudentDetails sd : list) {
            model.addRow(new Object[]{
                    sd.rollNumber, sd.name, sd.age, sd.fatherName,
                    sd.phoneNumber, sd.attedance, sd.active
            });
        }
    }

    void applySort() {
        int columnIndex = switch (sortColumnBox.getSelectedItem().toString()) {
            case "Name" -> 1;
            case "Age" -> 2;
            case "Father Name" -> 3;
            case "Phone Number" -> 4;
            default -> 1;
        };

        SortOrder order = sortOrderBox.getSelectedItem().equals("Ascending") ?
                SortOrder.ASCENDING : SortOrder.DESCENDING;

        List<RowSorter.SortKey> sortKeys = new ArrayList<>();
        sortKeys.add(new RowSorter.SortKey(columnIndex, order));
        sorter.setSortKeys(sortKeys);
    }

    void clearForm() {
        nameField.setText("");
        ageField.setText("");
        fatherNameField.setText("");
        phoneNumberField.setText("");
        attedanceField.setText("");
        activeBox.setSelected(false);
        selectedId = -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentApp::new);
    }
}
