package org.example.JoinExample;

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        MyThread t = new MyThread();
        t.start();

        System.out.println("Waiting for thread to finish...");
        t.join();  // main thread waits here

        System.out.println("Main thread resumes.");
    }
}
