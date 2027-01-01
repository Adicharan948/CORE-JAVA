package com.jdbc.Main;



import com.jdbc.Da.PrepareStatement;
import com.jdbc.model.Student;

public class Mainclass {

	public static void main(String[] args) {
		
		Student s=new Student();
		
		

		
		
		PrepareStatement ps=new PrepareStatement();
//		ps.insert(s);
	    ps.SelectData();
//		ps.callprocudure();
//		ps.callfunction();
       // ps.updateById(101, s)
        //ps.DeleteById(1);
	}

}


