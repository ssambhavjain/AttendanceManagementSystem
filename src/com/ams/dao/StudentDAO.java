package com.ams.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.ams.database.DBConnection;
import com.ams.model.Student;
public class StudentDAO {
    public void addStudent(Student student) {
        String sql = "INSERT INTO students(name, roll_no, course, semester) VALUES(?,?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getSemester());
            ps.executeUpdate();
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Student Added Successfully!"
            );
            ps.close();
            con.close();
        }
        catch (SQLException e) {
            if (e.getMessage().contains("students_roll_no_key")) {
                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "Roll Number already exists!"
                );
            } else {
                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "Error : " + e.getMessage()
                );
            }
        }
    }
    public void viewStudents() {
        String sql = "SELECT * FROM students";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n========== STUDENT LIST ==========");
            while (rs.next()) {
                System.out.println("ID        : " + rs.getInt("id"));
                System.out.println("Name      : " + rs.getString("name"));
                System.out.println("Roll No   : " + rs.getString("roll_no"));
                System.out.println("Course    : " + rs.getString("course"));
                System.out.println("Semester  : " + rs.getInt("semester"));
                System.out.println("-----------------------------------");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(String rollNo, String name, String course, int semester) {
        String sql = "UPDATE students SET name=?, course=?, semester=? WHERE roll_no=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setInt(3, semester);
            ps.setString(4, rollNo);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(String rollNo) {
        String sql = "DELETE FROM students WHERE roll_no=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchStudent(String rollNo) {
        String sql = "SELECT * FROM students WHERE roll_no = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("\n===== Student Found =====");
                System.out.println("ID        : " + rs.getInt("id"));
                System.out.println("Name      : " + rs.getString("name"));
                System.out.println("Roll No   : " + rs.getString("roll_no"));
                System.out.println("Course    : " + rs.getString("course"));
                System.out.println("Semester  : " + rs.getInt("semester"));
            } else {
                System.out.println("Student Not Found!");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public int getTotalStudents() {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM students";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getInt(1);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
}