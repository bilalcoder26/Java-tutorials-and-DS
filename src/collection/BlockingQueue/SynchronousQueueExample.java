package collection.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;

public class SynchronousQueueExample {
    public static void main(String[] args) {
        // Zero capacity - each put must wait for a take
        BlockingQueue<String> queue = new SynchronousQueue<>();

        //producer Thread
        Thread Producer = new Thread(() -> {
            try {
                System.out.println("Putting element");
                queue.put("message");
                System.out.println("element are successfully");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread Consumer = new Thread(() -> {
            try{
                Thread.sleep(1000);
                String msg = queue.take();
                System.out.println("Taken: " + msg);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        });
        Producer.start();
        Consumer.start();
    }
}
