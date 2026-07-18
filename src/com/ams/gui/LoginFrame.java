package com.ams.gui;
import javax.swing.*;
import java.awt.*;
import com.ams.dao.AdminDAO;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class LoginFrame extends JFrame {
    JLabel title;
    JLabel userLabel;
    JLabel passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton;
    public LoginFrame() {
        setTitle("Attendance Management System");
        setSize(500,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240,248,255));
        title = new JLabel("Attendance Management System");
        title.setBounds(60,30,400,40);
        title.setFont(new Font("Segoe UI",Font.BOLD,24));
        title.setForeground(new Color(25,118,210));
        add(title);
        userLabel = new JLabel("Username");
        userLabel.setBounds(70,100,100,30);
        userLabel.setFont(new Font("Segoe UI",Font.PLAIN,16));
        add(userLabel);
        userField = new JTextField();
        userField.setBounds(180,100,220,30);
        add(userField);
        userField.addActionListener(e -> passField.requestFocus());
        passLabel = new JLabel("Password");
        passLabel.setBounds(70,150,100,30);
        passLabel.setFont(new Font("Segoe UI",Font.PLAIN,16));
        add(passLabel);
        passField = new JPasswordField();
        passField.setBounds(180,150,220,30);
        add(passField);
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(180,220,120,40);
        loginButton.setBackground(new Color(25,118,210));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI",Font.BOLD,15));
        add(loginButton);
        passField.addActionListener(e -> loginButton.doClick());
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Login button clicked");
                String username = userField.getText();
                String password = new String(passField.getPassword());
                AdminDAO dao = new AdminDAO();
                System.out.println("Username = " + username);
                System.out.println("Password = " + password);
                System.out.println("Login Result = " + dao.login(username, password));
                if (dao.login(username, password)) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    dispose();
                    new DashboardFrame();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
                }
            }
        });
        setVisible(true);
    }
}