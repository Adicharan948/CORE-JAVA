package com.ExceptionHandling;

import java.io.File;
import java.io.IOException;

public class IOEXCEPTION {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		try {
		File f=new File("C:\\Users\\Hello\\Desktop\\excpetion\\hello.txt");
		f.createNewFile();
		}catch(IOException e) {
			
		}
		System.out.println("main method endedd");
		

	}

}
