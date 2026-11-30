package .vscode;

import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    static void addStudent(Scanner sc) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO students VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, dept);
        ps.setDouble(5, marks);
        ps.executeUpdate();

        System.out.println("Student Added Successfully!");
        ps.close();
        con.close();
    }

    static void displayStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(rs.getInt("student_id") + " " +
                rs.getString("student_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("department") + " " +
                rs.getDouble("marks"));
        }

        rs.close();
        st.close();
        con.close();
    }

    static void updateStudent(Scanner sc) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE students SET marks=? WHERE student_id=?");

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        ps.setDouble(1, marks);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Updated!" : "Student Not Found!");
        ps.close();
        con.close();
    }

    static void deleteStudent(Scanner sc) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM students WHERE student_id=?");

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Deleted!" : "Student Not Found!");
        ps.close();
        con.close();
    }
}
