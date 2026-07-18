package com.ams.gui;
import com.ams.dao.StudentDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
public class UpdateStudentFrame extends JFrame {
    JTextField rollField, nameField, courseField, semesterField;
    JButton updateBtn;
    public UpdateStudentFrame() {
        setTitle("Update Student");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("Roll No"));
        rollField = new JTextField();
        panel.add(rollField);
        panel.add(new JLabel("Name"));
        nameField = new JTextField();
        panel.add(nameField);
        panel.add(new JLabel("Course"));
        courseField = new JTextField();
        panel.add(courseField);
        panel.add(new JLabel("Semester"));
        semesterField = new JTextField();
        panel.add(semesterField);
        updateBtn = new JButton("Update Student");
        panel.add(new JLabel());
        panel.add(updateBtn);
        add(panel);
        rollField.addActionListener(e -> nameField.requestFocus());
        nameField.addActionListener(e -> courseField.requestFocus());
        courseField.addActionListener(e -> semesterField.requestFocus());
        semesterField.addActionListener(e -> updateBtn.doClick());
        updateBtn.addActionListener((ActionEvent e) -> {
            try {
                String rollNo = rollField.getText();
                String name = nameField.getText();
                String course = courseField.getText();
                int semester = Integer.parseInt(semesterField.getText());
                StudentDAO dao = new StudentDAO();
                dao.updateStudent(rollNo, name, course, semester);
                JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
                rollField.setText("");
                nameField.setText("");
                courseField.setText("");
                semesterField.setText("");
                rollField.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please Enter Valid Details");
            }
        });
        rollField.requestFocus();
        setVisible(true);
    }
}