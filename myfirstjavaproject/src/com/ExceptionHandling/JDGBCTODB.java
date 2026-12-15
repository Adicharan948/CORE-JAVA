package com.ExceptionHandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDGBCTODB {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main method Started");
		
		//classnotfoundException
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("succsefully");
		
		//SQLException
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","Root");
		
		
		Statement st=con.createStatement();
		
//		
		String sql="select * from employee";
		ResultSet rs=st.executeQuery(sql);
		
		
		while(rs.next()) {
			System.out.print(rs.getInt(1)+"   ");
			System.out.println(rs.getString(2)+"   ");
			System.out.println(rs.getInt(3)+"   ");
			System.out.println(".......................");
		}
		rs.close();
		st.close();
		con.close();
		

	}

}
