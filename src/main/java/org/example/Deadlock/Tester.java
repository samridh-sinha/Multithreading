package org.example.Deadlock;

public class Tester {


    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();

        new Thread(()->{

        }).start();


        new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1 is has acquired lock1 ");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (lock2) {
                    System.out.println("Thread 1 is has acquired lock2 ");
                }
            }

        }, "thread1").start();


        new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2 is has acquired lock2 ");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (lock1) {
                    System.out.println("Thread 2 is has acquired lock1 ");
                }
            }

        }, "thread2").start();






        //To fix it ✅ Always acquire locks in a fixed order:
        //so in thread 2 just chnage the rder of acquireing the  locks change from lock2 to lock 1


        new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 2 is has acquired lock2 ");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (lock2) {
                    System.out.println("Thread 2 is has acquired lock1 ");
                }
            }

        }, "thread2").start();



    }
}
