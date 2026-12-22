package com.jdbc.Da;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCTODB {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("succsefully");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","Root");
		
		 System.out.println("Connection established successfully");
		
		Statement st=con.createStatement();
		
		int n=st.executeUpdate("insert into employee values(1,'sai',100000)");

        System.out.println(n + " row inserted successfully");
		
		 st.close();
		con.close();
		
	}

	
	
}
