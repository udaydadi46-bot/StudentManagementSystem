package com.sms;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class StudentDAO {
    public void addStudent(Student student) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getGender());
            ps.setString(5, student.getBranch());
            ps.setInt(6, student.getYear());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getEmail());
            ps.setDouble(9, student.getCgpa());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            } else {
                System.out.println("Failed to Add Student.");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Gender  : " + rs.getString("gender"));
                System.out.println("Branch  : " + rs.getString("branch"));
                System.out.println("Year    : " + rs.getInt("year"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("Email   : " + rs.getString("email"));
                System.out.println("CGPA    : " + rs.getDouble("cgpa"));
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchStudentById(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Gender  : " + rs.getString("gender"));
                System.out.println("Branch  : " + rs.getString("branch"));
                System.out.println("Year    : " + rs.getInt("year"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("Email   : " + rs.getString("email"));
                System.out.println("CGPA    : " + rs.getDouble("cgpa"));
            } else {
                System.out.println("Student not found!");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchStudentByName(String name) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students WHERE name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Gender  : " + rs.getString("gender"));
                System.out.println("Branch  : " + rs.getString("branch"));
                System.out.println("Year    : " + rs.getInt("year"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("Email   : " + rs.getString("email"));
                System.out.println("CGPA    : " + rs.getDouble("cgpa"));
            }
            if (!found) {
                System.out.println("Student not found!");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(int id, String name, int age,
                              String gender, String branch,
                              int year, String phone,
                              String email, double cgpa) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE students SET name=?, age=?, gender=?, branch=?, year=?, phone=?, email=?, cgpa=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, branch);
            ps.setInt(5, year);
            ps.setString(6, phone);
            ps.setString(7, email);
            ps.setDouble(8, cgpa);
            ps.setInt(9, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void sortByName() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students ORDER BY name ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Gender  : " + rs.getString("gender"));
                System.out.println("Branch  : " + rs.getString("branch"));
                System.out.println("Year    : " + rs.getInt("year"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("Email   : " + rs.getString("email"));
                System.out.println("CGPA    : " + rs.getDouble("cgpa"));
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void sortByCgpa() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students ORDER BY cgpa DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("----------------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("CGPA: " + rs.getDouble("cgpa"));
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void totalStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT COUNT(*) FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Total Students: " + rs.getInt(1));
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void displayTopper() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students ORDER BY cgpa DESC LIMIT 1";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("\n===== TOPPER DETAILS =====");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("CGPA: " + rs.getDouble("cgpa"));
            } else {
                System.out.println("No students found!");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean isIdExists(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            boolean exists = rs.next();
            rs.close();
            ps.close();
            con.close();
            return exists;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
