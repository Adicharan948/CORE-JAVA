package com.oops.polymorphism;

import java.util.Scanner;

//wap to print Area of  Traingle,Rectangle,Square,circle
public class MethodOverloading5 {
	void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a base:");
		double base = sc.nextDouble();

		System.out.println("Enter a height:");
		double height = sc.nextDouble();

		System.out.println("Area of triangle is:" + findArea(base, height));
		
		
		System.out.println("Enter a radius:");
		double r = sc.nextDouble();
		
		System.out.println("Area of circle is:" + findArea(r));

	}

	double findArea(double b, double h) {
		return 0.5 * b * h;
	}
	
	double findArea(double radius) {
		return Math.PI*radius*radius;
	}
}
