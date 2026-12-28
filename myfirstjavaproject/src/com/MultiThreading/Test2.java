//1.Create a Java program to simulate a traffic signal using multithreading.
//Display Red (5 sec), Yellow (2 sec), and Green (5 sec) in sequence by using the Thread.sleep() method. 
//Print each signal before pausing for its specified duration.


package com.MultiThreading;

//public class Test2 extends Thread {
//
//	public static void main(String[] args) {
//		Test2 t=new Test2();
//		t.start();
//
//	}
//	
//	
//	@Override
////	public void run() {
////		try {
////			Thread.sleep(5000);
////			System.out.println("Red");
////		}catch(Exception e) {
////			System.out.println(e);
////		}try {
////			Thread.sleep(2000);
////			System.out.println("Yellow");
////		}catch(Exception ae) {
////			System.out.println(ae);
////		}try {
////			Thread.sleep(5000);
////			System.out.println("Green");
////		}catch(Exception se) {
////			System.out.println(se);
////		}
////	}
//	
//	public void run() {
//        try {
//            System.out.println("Red");
//            Thread.sleep(5000);
//
//            System.out.println("Yellow");
//            Thread.sleep(2000);
//
//            System.out.println("Green");
//            Thread.sleep(5000);
//
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}



public class Test2 extends Thread {
    public void run() {
        try {
            System.out.println("Red");
            Thread.sleep(5000); // 5 sec padukuntundi
            System.out.println("Yellow");
        } catch (InterruptedException e) {
            System.out.println("Evaro nannu leparu! Exception vachindi");
        }
    }

    public static void main(String[] args) {
        Test2 t = new Test2();
        t.start();

        // Main thread 2 sec tarvatha interrupt chesthundi
        try { Thread.sleep(2000); } catch(Exception e) {}
        
        t.interrupt(); // <-- Ikkada disturb chesthunnam
    }
}
