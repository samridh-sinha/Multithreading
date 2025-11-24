package org.example.JoinExample;

public class MyThread extends Thread{

    public void run() {
        System.out.println("Thread is running...");
        try {
            Thread.sleep(2000); // simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread finished.");
    }
}
