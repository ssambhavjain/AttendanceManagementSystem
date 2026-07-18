package com.ams.gui;
import com.ams.dao.StudentDAO;
import com.ams.model.Student;
import javax.swing.*;
import java.awt.*;
public class AddStudentFrame extends JFrame {
    JLabel titleLabel, nameLabel, rollLabel, courseLabel, semesterLabel;
    JTextField nameField, rollField, courseField, semesterField;
    JButton saveButton, clearButton;
    public AddStudentFrame() {
        setTitle("Add Student");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240,248,255));
        titleLabel = new JLabel("Add Student");
        titleLabel.setBounds(160,20,250,40);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(new Color(25,118,210));
        add(titleLabel);
        nameLabel = new JLabel("Name");
        nameLabel.setBounds(60,90,100,30);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(180,90,220,30);
        add(nameField);
        rollLabel = new JLabel("Roll No");
        rollLabel.setBounds(60,140,100,30);
        add(rollLabel);
        rollField = new JTextField();
        rollField.setBounds(180,140,220,30);
        add(rollField);
        courseLabel = new JLabel("Course");
        courseLabel.setBounds(60,190,100,30);
        add(courseLabel);
        courseField = new JTextField();
        courseField.setBounds(180,190,220,30);
        add(courseField);
        semesterLabel = new JLabel("Semester");
        semesterLabel.setBounds(60,240,100,30);
        add(semesterLabel);
        semesterField = new JTextField();
        semesterField.setBounds(180,240,220,30);
        add(semesterField);
        nameField.addActionListener(e -> rollField.requestFocus());
        rollField.addActionListener(e -> courseField.requestFocus());
        courseField.addActionListener(e -> semesterField.requestFocus());
        saveButton = new JButton("Save");
        saveButton.setBounds(100,320,120,40);
        saveButton.setBackground(new Color(25,118,210));
        saveButton.setForeground(Color.WHITE);
        add(saveButton);
        clearButton = new JButton("Clear");
        clearButton.setBounds(260,320,120,40);
        add(clearButton);
        semesterField.addActionListener(e -> saveButton.doClick());
        saveButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String roll = rollField.getText().trim();
                String course = courseField.getText().trim();
                if(name.isEmpty() || roll.isEmpty() || course.isEmpty() || semesterField.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this,"Please fill all fields.");
                    return;
                }
                int semester;
                try{
                    semester = Integer.parseInt(semesterField.getText());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(this,"Semester must be a number.");
                    return;
                }
                if(semester<1 || semester>8){
                    JOptionPane.showMessageDialog(this,"Semester must be between 1 and 8.");
                    return;
                }
                Student student = new Student(name, roll, course, semester);
                StudentDAO dao = new StudentDAO();
                dao.addStudent(student);
                nameField.setText("");
                rollField.setText("");
                courseField.setText("");
                semesterField.setText("");
                nameField.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please Enter Valid Details");
            }
        });
        clearButton.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            courseField.setText("");
            semesterField.setText("");
            nameField.requestFocus();
        });
        nameField.requestFocus();
        setVisible(true);
    }
}