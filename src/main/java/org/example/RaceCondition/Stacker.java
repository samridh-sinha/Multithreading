package org.example.RaceCondition;

import java.util.Arrays;

public class Stacker {

    private int[] elements;
    private int stackTop;
    Object lock;

    public Stacker(int capacity) {
        this.elements = new int[capacity];
        this.stackTop = -1;
        lock = new Object();
    }


//    public synchronized boolean push(int element) {
//        if (isFull())
//            return false;
//        ++stackTop;
//
//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        elements[stackTop] = element;
//        return true;
//    }


    public boolean push(int element) {
        synchronized (lock) {
            if (isFull())
                return false;
            ++stackTop;

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            elements[stackTop] = element;
            return true;
        }

    }


//    public synchronized int pop() {
//        if (isEmpty()) return Integer.MAX_VALUE;
//
//        int element = elements[stackTop];
//
//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        stackTop--;
//        return element;
//    }


    public int pop() {
        synchronized (lock) {
            if (isEmpty()) return Integer.MAX_VALUE;

            int element = elements[stackTop];

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            stackTop--;
            return element;
        }

    }

    private boolean isEmpty() {
        return stackTop < 0;
    }

    private boolean isFull() {
        return stackTop > elements.length - 1;
    }

    @Override
    public String toString() {
        return "Stacker{" +
                "elements=" + Arrays.toString(elements) +
                ", stackTop=" + stackTop +
                '}';
    }
}
