package org.example.Executors;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TesterAgain {


    public static void main(String[] args)  {
        ExecutorService service = Executors.newFixedThreadPool(10);

        List<Future> futures = new ArrayList<>();

        for (int i = 0;i<100;i++) {
            futures.add(service.submit(new Task1()));
        }


        for (int i=0;i<100;i++) {

            Future<Integer> future = futures.get(i);
            try {
                Integer ans = future.get();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }





    }
}
