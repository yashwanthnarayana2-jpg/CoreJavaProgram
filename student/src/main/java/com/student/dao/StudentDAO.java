package com.student.dao;
import java.sql.*;
import com.student.StudentModel;
public class StudentDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/practicing";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";

    public Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    public void insertStudent(StudentModel student) {
        try {
            Connection con = getConnection();
            System.out.println("hello");
            String sql = "INSERT INTO studentdb(name, email, course) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.executeUpdate();
           
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }
 
