
package com.MultiThreading;

class Mythread4 extends Thread {

    public void run() {
        for (int i = 1; i <= 50; i++) {
            System.out.println("t1:" + i);
        }
    }
}

class Mythread5 extends Thread {

    Mythread6 m3;

    Mythread5(Mythread6 m3) {
        this.m3 = m3;
    }

    public void run() {
        for (int i = 50; i <= 100; i++) {

            if (i == 75) {
                m3.start();

                try {
                    m3.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println("t2:" + i);
        }
    }
}

class Mythread6 extends Thread {

    public void run() {
        for (int i = 100; i <= 150; i++) {
            System.out.println("t3:" + i);
        }
    }
}

public class Test10 {

    public static void main(String[] args) {

        Mythread4 m1 = new Mythread4();
        Mythread6 m3 = new Mythread6();

        Mythread5 m2 = new Mythread5(m3);

        m1.start();

        try {
            m1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        m2.start();
    }
}
