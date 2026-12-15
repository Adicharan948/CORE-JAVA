package com.ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class FILENOTGFOUNDEXCEPTION {

	public static void main(String[] args) throws IOException, InterruptedException {

		System.out.println("main method");

		FileReader fr = new FileReader("C:\\Users\\Hello\\Desktop\\excpetion\\hello.txt");

		int i = fr.read();

//		while (i! =-1) {
//			System.out.println(charAt(i));
//			i = fr.read();
//		}

		// InterruptedException
		Thread.sleep(1010);
		System.out.println("main endedd");

	}
}
