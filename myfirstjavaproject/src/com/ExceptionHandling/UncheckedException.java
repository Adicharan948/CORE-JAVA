package com.ExceptionHandling;


import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Main method Started");

		try {
			System.out.println("Enter a number:");
			int a = sc.nextInt();
			System.out.println("Enter b number:");
			int b = sc.nextInt();
			
			System.out.println(a / b);
			String s="java";
			System.out.println(s.length());
			
			int[]arr= {1,2,3,4};
			System.out.println(arr[1]);
			
			String s1="java is simple";
			int c=a/b;
			System.out.println(s1.charAt(c));
			
			class A{
				
			}
			
			class B extends A{
				
			}
			//child reference and parent object is ClassCastException
			B obj=(B) new A();
		

		} catch (NullPointerException e) {
			System.out.println("in catch");
			e.printStackTrace();
		} catch (ArithmeticException AE) {
			System.err.println("in catch");
			AE.printStackTrace();
		}catch(InputMismatchException ie) {
			System.err.println("in catch");
			ie.printStackTrace();	
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println("in catch");
			e.printStackTrace();
		}catch(StringIndexOutOfBoundsException si) {
			System.out.println("in catch");
			si.printStackTrace();
		}catch(ClassCastException ce) {
			System.out.println("in catch");
			ce.printStackTrace();
		}
		System.out.println("Good morning man");
		System.out.println("Good day");
		System.out.println("How are you man ");

	}

}
