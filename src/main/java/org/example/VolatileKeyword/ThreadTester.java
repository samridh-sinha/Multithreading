package org.example.VolatileKeyword;

public class ThreadTester {


    public static void main(String[] args) throws InterruptedException {

        MyThread myThread = new MyThread();
        myThread.start();


        Thread.sleep(1000);

        myThread.stopRunning();


    }
}
