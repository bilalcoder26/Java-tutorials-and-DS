package collection.BlockingQueue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ArrayBlockingQueueExample {
    public static void main(String[] args) {
        // Fixed capacity of 3
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(3);
        try{
            queue.put("A");
            queue.put("B");
            queue.put("C");
            queue.put("D");// blocks here because queue is full
            System.out.println(queue.take());
            System.out.println(queue.take());
            System.out.println(queue.take());
//            System.out.println(queue.take());
        } catch (InterruptedException e) {

        }
    }
}
