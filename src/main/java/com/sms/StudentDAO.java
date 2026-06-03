package com.sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

     public void addStudent(
            int id,
            String name,
            int marks
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO students VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            ps.setString(2, name);

            ps.setInt(3, marks);

            ps.executeUpdate();

            System.out.println(
                    "Student Added Successfully"
            );

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void viewStudents() {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "SELECT * FROM students";

        PreparedStatement ps =
                con.prepareStatement(query);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            int id =
                    rs.getInt("id");

            String name =
                    rs.getString("name");

            int marks =
                    rs.getInt("marks");

            System.out.println(
                    id + " " +
                    name + " " +
                    marks
            );
        }

        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}
public void updateStudent(
        int id,
        int marks
) {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "UPDATE students SET marks = ? WHERE id = ?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, marks);

        ps.setInt(2, id);

        ps.executeUpdate();

        System.out.println(
                "Student Updated Successfully"
        );

        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}

public void deleteStudent(
        int id
) {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "DELETE FROM students WHERE id = ?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, id);

        ps.executeUpdate();

        System.out.println(
                "Student Deleted Successfully"
        );

        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}
    
}
