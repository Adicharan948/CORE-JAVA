package com.jdbc.Da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.model.Student;
import com.jdbc.utility.DBconnection;
import com.mysql.cj.jdbc.CallableStatement;

public class PrepareStatement {

	Connection con = null;

	public void insert(Student s) {

		try {
			con = DBconnection.getConnection();

			PreparedStatement pt = con.prepareStatement("insert into employee values(?,?,?)");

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

			PreparedStatement pt = con.prepareStatement("SELECT * FROM employee");

			ResultSet rs = pt.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void callprocudure() {

		try {
			con = DBconnection.getConnection();
			java.sql.CallableStatement cs = con.prepareCall("{call new_procedure2(?,?)}");
			cs.setInt(1, 7839);
			cs.registerOutParameter(2, java.sql.Types.INTEGER);
			cs.execute();
			int n = cs.getInt(2);
			System.out.println(n);
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void callfunction() {

		try {
			con = DBconnection.getConnection();
			// java.sql.CallableStatement cs=con.prepareCall("{?=call new_function1()}");
			// only out
			java.sql.CallableStatement cs = con.prepareCall("{?=call new_function1(?)}");// in and out
			cs.registerOutParameter(1, java.sql.Types.INTEGER);
			cs.setInt(2, 123);
			cs.execute();
			int n = cs.getInt(1);
			System.out.println(n);
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void updateById(int empno, Student s) {

	    try {
	        con = DBconnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE employee SET ename=?, sal=? WHERE empno=?"
	        );

	        ps.setString(1, s.getName());
	        ps.setInt(2, s.getMarks());
	        ps.setInt(3, empno);

	        int n = ps.executeUpdate();

	        if (n > 0) {
	            System.out.println(n + " row affected");
	        } else {
	            System.out.println("Something went wrong");
	        }

	        con.close();

	    } catch (Exception e) {
	        System.out.println(e);
	    }
	}
	
	public void DeleteById(int empno) {

	    try {
	        con = DBconnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "delete from employee WHERE empno=?"
	        );

	       ps.setInt(1, empno);

	        int n = ps.executeUpdate();

	        if (n > 0) {
	            System.out.println(n + " row affected");
	        } else {
	            System.out.println("Something went wrong");
	        }

	        con.close();

	    } catch (Exception e) {
	        System.out.println(e);
	    }
	}
}