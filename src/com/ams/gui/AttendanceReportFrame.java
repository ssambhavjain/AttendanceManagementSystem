package com.ams.gui;
import com.ams.database.DBConnection;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class AttendanceReportFrame extends JFrame {
    JTable table;
    DefaultTableModel model;
    JTextField rollField;
    JButton percentageButton;
    JButton exportButton;
    JLabel resultLabel;
    public AttendanceReportFrame() {
        setTitle("Attendance Report");
        setSize(950,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Roll No"));
        rollField = new JTextField(12);
        topPanel.add(rollField);
        percentageButton = new JButton("Attendance %");
        topPanel.add(percentageButton);
        exportButton = new JButton("Export PDF");
        topPanel.add(exportButton);
        resultLabel = new JLabel(" ");
        resultLabel.setForeground(Color.BLUE);
        topPanel.add(resultLabel);
        add(topPanel, BorderLayout.NORTH);
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("Date");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);
        loadAttendance();
        percentageButton.addActionListener(e -> {
            String roll = rollField.getText().trim();
            if (roll.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter Roll Number");
                return;
            }
            showPercentage(roll);
        });
        exportButton.addActionListener(e -> exportPDF());
        setVisible(true);
    }
    private void loadAttendance() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = """
                SELECT s.id,
                       s.name,
                       s.roll_no,
                       a.attendance_date,
                       a.status
                FROM students s
                JOIN attendance a
                ON s.id = a.student_id
                ORDER BY a.attendance_date DESC
                """;
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getDate("attendance_date"),
                        rs.getString("status")
                });
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error Loading Attendance");
        }
    }
    private void showPercentage(String rollNo) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = """
                SELECT
                s.name,
                COUNT(*) AS total,
                SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) AS present
                FROM students s
                JOIN attendance a
                ON s.id = a.student_id
                WHERE s.roll_no = ?
                GROUP BY s.name
                """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                int total = rs.getInt("total");
                int present = rs.getInt("present");
                double percentage = (present * 100.0) / total;
                resultLabel.setText(
                        "Name : " + name
                                + " | Total : " + total
                                + " | Present : " + present
                                + " | Attendance : "
                                + String.format("%.2f", percentage) + "%"
                );
            } else {
                resultLabel.setText("Student Not Found");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error Calculating Attendance");
        }
    }
    private void exportPDF() {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document,
                    new FileOutputStream("AttendanceReport.pdf"));
            document.open();
            document.add(new Paragraph("ATTENDANCE MANAGEMENT SYSTEM"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("ATTENDANCE REPORT"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("========================================================"));
            document.add(new Paragraph(" "));
            for (int i = 0; i < table.getRowCount(); i++) {
                String row =
                        "ID : " + table.getValueAt(i, 0)
                                + " | Name : " + table.getValueAt(i, 1)
                                + " | Roll No : " + table.getValueAt(i, 2)
                                + " | Date : " + table.getValueAt(i, 3)
                                + " | Status : " + table.getValueAt(i, 4);
                document.add(new Paragraph(row));
            }
            document.add(new Paragraph(" "));
            document.add(new Paragraph("========================================================"));
            document.add(new Paragraph("Generated Successfully"));
            document.close();
            JOptionPane.showMessageDialog(
                    this,
                    "PDF Exported Successfully!\n\nFile Saved As:\nAttendanceReport.pdf"
            );
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error Exporting PDF"
            );
        }
    }
}