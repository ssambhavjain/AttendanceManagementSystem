package com.ams.dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.ams.database.DBConnection;
public class AttendanceDAO {
    public void markAttendance(int studentId, Date date, String status) {
        String sql = "INSERT INTO attendance(student_id, attendance_date, status) VALUES(?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setDate(2, date);
            ps.setString(3, status);
            ps.executeUpdate();
            System.out.println("Attendance Marked Successfully!");
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void viewAttendance() {
        String sql = """
                SELECT s.id,
                       s.name,
                       s.roll_no,
                       a.attendance_date,
                       a.status
                FROM students s
                JOIN attendance a
                ON s.id = a.student_id
                ORDER BY a.attendance_date
                """;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n========== ATTENDANCE ==========");
            while (rs.next()) {
                System.out.println("Student ID : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Roll No    : " + rs.getString("roll_no"));
                System.out.println("Date       : " + rs.getDate("attendance_date"));
                System.out.println("Status     : " + rs.getString("status"));
                System.out.println("-------------------------------------");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void attendancePercentage(int studentId) {
        String sql = """
                SELECT
                COUNT(*) AS total,
                SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END) AS present
                FROM attendance
                WHERE student_id = ?
                """;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int total = rs.getInt("total");
                int present = rs.getInt("present");
                if (total == 0) {
                    System.out.println("No Attendance Found!");
                } else {
                    double percentage = (present * 100.0) / total;
                    System.out.println("Total Classes : " + total);
                    System.out.println("Present       : " + present);
                    System.out.printf("Attendance    : %.2f%%\n", percentage);
                }
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public int getTodayPresentCount() {
        int count = 0;
        String sql = """
                SELECT COUNT(*)
                FROM attendance
                WHERE attendance_date = CURRENT_DATE
                AND status = 'Present'
                """;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    public int getTodayAbsentCount() {
        int count = 0;
        String sql = """
                SELECT COUNT(*)
                FROM attendance
                WHERE attendance_date = CURRENT_DATE
                AND status = 'Absent'
                """;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    public boolean studentExists(int studentId) {
        String sql = "SELECT id FROM students WHERE id = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            boolean exists = rs.next();
            rs.close();
            ps.close();
            con.close();
            return exists;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}