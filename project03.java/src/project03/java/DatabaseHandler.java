package project03.java;

import java.sql.*;

public class DatabaseHandler {
    private Connection conn;

    public DatabaseHandler() {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:students.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id TEXT, name TEXT, gender TEXT, dob TEXT, address TEXT)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertStudent(String id, String name, String gender, String dob, String address) {
        try {
            String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setString(4, dob);
            ps.setString(5, address);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllStudents() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM students");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}