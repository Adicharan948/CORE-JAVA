package com.jdbc.Da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.model.Student;
import com.jdbc.utility.DBconnection;

public class PrepareStatement {

    Connection con = null;

    public void insert(Student s) {

        try {
            con = DBconnection.getConnection();

            PreparedStatement pt = con.prepareStatement(
                "insert into employee values(?,?,?)"
            );

            pt.setInt(1, s.getId());
            pt.setString(2, s.getName());
            pt.setInt(3, s.getMarks());

            int n = pt.executeUpdate();

            if (n > 0) {
                System.out.println(n + " row affected");
            } else {
                System.out.println("Something went wrong");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void SelectData() {

        try {
            con = DBconnection.getConnection();

            PreparedStatement pt = con.prepareStatement(
                "SELECT * FROM employee"
            );

            ResultSet rs = pt.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + ":" +
                    rs.getString(2) + ":" +
                    rs.getInt(3)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}