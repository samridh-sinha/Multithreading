package org.example.multithreading;

public class ThreadTester {


    public static void main(String[] args) {
        System.out.println("The main thread is starting ");
        Thread1 t1 = new Thread1("Hello");
        //t1 is a user thread so even when the main thread is stopped it will continue to
        //run till there is no user thread is running
//        t1.setDaemon(true);
        //If a thread is daemon thread the execution is based on the jvm.
        t1.start();

        System.out.println("The main thread is exiting ");


        Thread t2 = new Thread(new Thread2(), "thread2");
        t2.start();

        Thread t3 = new Thread(() -> {
            System.out.println("Thread is running inside a lambda");
        }, "myCustomThread");


        t3.start();





    }
}
