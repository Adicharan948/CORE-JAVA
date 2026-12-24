package com.jdbc.Main;



import com.jdbc.Da.PrepareStatement;
import com.jdbc.model.Student;

public class Mainclass {

	public static void main(String[] args) {
		
		Student s=new Student();
		
		s.setId(6);
		s.setName("bani");
		s.setMarks(100);
		

		
		PrepareStatement ps=new PrepareStatement();
		ps.insert(s);
		ps.SelectData();
	}

}


