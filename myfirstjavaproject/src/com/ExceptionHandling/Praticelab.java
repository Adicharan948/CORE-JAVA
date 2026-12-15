package com.ExceptionHandling;

import java.util.Scanner;

public class Praticelab {

	public static void main(String[] args) {
		
		System.out.println("main method Satrted");
		
		Scanner sc=new Scanner(System.in);
		
		try {
			System.out.println("Enter a string:");
			String s1=sc.next();
			
			System.out.println("Enter a string:");
			String s2=sc.next();
			
			int a=Integer.parseInt(s1);
			int b=Integer.parseInt(s2);
			
			
			int c=a/b;
			System.out.println(c);
			
			
			int []arr= {10,20,30,45,56};
			System.out.println("Enter the index of element to find:");
			int i=sc.nextInt();
			System.out.println("element found at index:"+arr[i]);
			
		}catch(NumberFormatException NF) {
			NF.printStackTrace();
			
		}catch(ArithmeticException AE) {
			AE.printStackTrace();
			
		}catch(ArrayIndexOutOfBoundsException AI) {
			AI.printStackTrace();
			
		}
		
		System.out.println("main method eneded");
		
sc.close();
	}
	

}


//1.Create a Java program that performs the following operations:
//Ask the user to enter two numbers as Strings.
//Convert the Strings into integers using Integer.parseInt().
//Divide the first number by the second number.
//Handle ArithmeticException if the second number is 0.
//Create an integer array containing 5 elements.
//Ask the user to enter an array index and display the element at that index.
//Handle ArrayIndexOutOfBoundsException if the index is invalid.
//If the user enters an invalid number while converting the String to an integer, handle NumberFormatException.
//Use separate catch blocks for all three exceptions.