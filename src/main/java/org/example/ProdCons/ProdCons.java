package org.example.ProdCons;

public class ProdCons {


    public static void main(String[] args) {
        BlockingQueue queue = new BlockingQueue(10);

        new Thread(() -> {
            for (int i = 0;i<10;i++) {
                System.out.println("Adding element "+i);
                queue.add(i);
            }
        }).start();


        new Thread(() -> {
            for (int i = 0;i<10;i++) {
                int remove = queue.remove();
                System.out.println("Removing element "+remove);
            }
        }).start();
    }
}
