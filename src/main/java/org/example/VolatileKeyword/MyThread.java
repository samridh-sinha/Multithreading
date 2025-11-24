package org.example.VolatileKeyword;

public class MyThread extends Thread {


    //If running is not volatile, the thread might never stop,
    // because it’s reading a cached copy of running,
    // not the updated value set by stopRunning().
    private volatile boolean running = true;

    @Override
    public void run() {
        while (running) {
            // work
            System.out.println("Im running");
        }
    }

    public void stopRunning() {
        running = false;
    }
}
