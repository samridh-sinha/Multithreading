package org.example.multithreading;

public class Thread2 implements Runnable{

    //Its nothing but a functional inbterface
    @Override
    public void run() {
        for (int i=0;i<5;i++) {
            System.out.println(Thread.currentThread().getName()+" "+i);
        }
    }
}
