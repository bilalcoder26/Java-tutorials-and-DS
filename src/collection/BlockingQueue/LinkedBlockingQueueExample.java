package collection.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class LinkedBlockingQueueExample {
    public static void main(String[] args) {
            // Unbounded (no capacity limit)
         BlockingQueue<String> unbounded = new LinkedBlockingQueue<>();

         // Bounded (capacity 10)
         BlockingQueue<String> bounded = new LinkedBlockingQueue<>(10);

         try {
             unbounded.put("Hello");
             unbounded.put("World");

             System.out.println(unbounded.take());  // Hello
         } catch (InterruptedException e) {}
    }
}
