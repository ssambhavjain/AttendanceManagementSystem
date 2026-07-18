package com.ams.gui;

import com.ams.dao.StudentDAO;

import javax.swing.*;
import java.awt.*;

public class DeleteStudentFrame extends JFrame {

    JLabel rollLabel;
    JTextField rollField;
    JButton deleteButton;
    JButton cancelButton;

    public DeleteStudentFrame() {

        setTitle("Delete Student");

        setSize(400,250);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(new Color(240,248,255));

        rollLabel = new JLabel("Enter Roll No");

        rollLabel.setBounds(40,40,120,30);

        rollField = new JTextField();

        rollField.setBounds(160,40,170,30);

        deleteButton = new JButton("Delete");

        deleteButton.setBounds(60,120,100,40);

        deleteButton.setBackground(Color.RED);

        deleteButton.setForeground(Color.WHITE);

        cancelButton = new JButton("Cancel");

        cancelButton.setBounds(210,120,100,40);

        add(rollLabel);
        add(rollField);
        add(deleteButton);
        add(cancelButton);
        rollField.addActionListener(e -> deleteButton.doClick());
        rollField.requestFocus();
        deleteButton.addActionListener(e -> {
            String rollNo = rollField.getText();
            if (rollNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Roll Number");
                rollField.requestFocus();
                return;
            }
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );
            if (option == JOptionPane.YES_OPTION) {
                StudentDAO dao = new StudentDAO();
                dao.deleteStudent(rollNo);
                JOptionPane.showMessageDialog(this, "Student Deleted Successfully");
                rollField.setText("");
                rollField.requestFocus();
            }
        });
        cancelButton.addActionListener(e -> dispose());
        setVisible(true);
    }
}