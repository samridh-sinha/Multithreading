package org.example.ProdCons;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue {

    private Queue<Integer> queue;
    private int capacity;


    public BlockingQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new LinkedList<>();
    }


    public Boolean add(int value) {
        synchronized (queue) {
            //Not using if because if there are 2 threads waiting to add then there will always be a check
            //For the second thread to check the condition before it acquires the lock
            while (queue.size() >= capacity) {
                try {
                    queue.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            queue.add(value);
            //Notify all the threads that an element has been added
            //Now all the threads were waiting can now run
            queue.notifyAll();
            return true;
        }

    }


    public int remove() {
        synchronized (queue) {
            //Not using if because if there are 2 threads waiting to add then there will always be a check
            //For the second thread to check the condition before it acquires the lock
            while (queue.size() == 0) {
                //Now the size of the queue is 0
                //It can not remove elements from the queue
                //So it must wait till other thread adds an element to the queue
                try {
                    queue.wait();
                    //Now this thread will release the lock till a thread adds an
                    //element to the queue
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            Integer element = queue.poll();
            queue.notifyAll();
            return element;
        }
    }
}
