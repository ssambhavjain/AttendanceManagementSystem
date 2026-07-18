package com.ams.gui;

import com.ams.dao.AttendanceDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class AttendanceFrame extends JFrame {

    JLabel idLabel;
    JLabel statusLabel;

    JTextField idField;

    JComboBox<String> statusBox;

    JButton markButton;
    JButton clearButton;

    public AttendanceFrame() {

        setTitle("Attendance");

        setSize(450,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(new Color(240,248,255));

        idLabel = new JLabel("Student ID");

        idLabel.setBounds(50,50,100,30);

        add(idLabel);

        idField = new JTextField();

        idField.setBounds(170,50,180,30);

        add(idField);

        statusLabel = new JLabel("Status");

        statusLabel.setBounds(50,110,100,30);

        add(statusLabel);

        statusBox = new JComboBox<>();

        statusBox.addItem("Present");
        statusBox.addItem("Absent");

        statusBox.setBounds(170,110,180,30);

        add(statusBox);

        markButton = new JButton("Mark Attendance");

        markButton.setBounds(60,190,140,40);

        add(markButton);

        clearButton = new JButton("Clear");

        clearButton.setBounds(230,190,120,40);

        add(clearButton);
        idField.addActionListener(e -> statusBox.requestFocus());
        statusBox.addActionListener(e -> markButton.doClick());
        idField.requestFocus();

        markButton.addActionListener(e -> {

            try {
                if(idField.getText().trim().isEmpty()){

                    JOptionPane.showMessageDialog(this,"Enter Student ID");

                    return;
                }

                int id = Integer.parseInt(idField.getText());

                String status = statusBox.getSelectedItem().toString();

                AttendanceDAO dao = new AttendanceDAO();
                if (!dao.studentExists(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student ID does not exist!"
                    );

                    idField.requestFocus();

                    return;
                }

                dao.markAttendance(
                        id,
                        new Date(System.currentTimeMillis()),
                        status
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Attendance Marked Successfully"
                );
                idField.setText("");
                statusBox.setSelectedIndex(0);
                idField.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input"
                );
                idField.requestFocus();
            }
        });
        clearButton.addActionListener(e -> {
            idField.setText("");
            statusBox.setSelectedIndex(0);
            idField.requestFocus();
        });
        setVisible(true);
    }
}