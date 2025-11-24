package org.example.RaceCondition;

public class ThreadTest {


    public static void main(String[] args) {
        System.out.println("Inside the main thread ");
        Stacker stack = new Stacker(10);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("pushing element "+i+" into the stack");
                stack.push(10);
            }
        }, "pusher");


        new Thread(()->{

        });





        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("popping element  from  the stack");
                stack.pop();
            }
        }, "poper");


        t1.start();
        t2.start();

        /*Whichever thread acquires the lock first gets to run their method
        * */



        System.out.println(stack);
        System.out.println("main thread is ending");



    }
}
