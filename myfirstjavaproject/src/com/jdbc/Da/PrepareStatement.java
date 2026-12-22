package com.jdbc.Da;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PrepareStatement {

	public void insert() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79", "root", "Root");

			PreparedStatement pt = con.prepareStatement("insert into employee values(?,?,?)");
			pt.setInt(1, 103);
			pt.setString(2, "pai");
			pt.setInt(3, 100000);

			int n = pt.executeUpdate();

			if (n > 0) {
				System.out.println(n + "row affected");
			} else {
				System.out.println("something went wrong");
			}
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void SelectData() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79", "root", "Root");

			PreparedStatement pt = con.prepareStatement("Select * from Employee");

			ResultSet rs = pt.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}
			
			con.close();
		} catch (Exception ae) {
			System.out.println(ae);
		}

	}


}
