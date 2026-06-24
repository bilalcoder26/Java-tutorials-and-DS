package concepts.MultiThreading.SharedBuffer;

import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {
    private Queue<Integer> buffer = new LinkedList<>();
    private int capacity = 5;

             // Producer adds data to buffer
    public synchronized void produce(int value) throws InterruptedException {
         // Wait if buffer is full
         while (buffer.size() == capacity) {
             System.out.println("Buffer full. Producer waiting...");
             wait();
         }

         // Add item to buffer
         buffer.add(value);
         System.out.println("Produced: " + value + " | Buffer size: " + buffer.size());

         // Notify consumer that data is available
         notify();
     }

            // Consumer removes data from buffer
    public synchronized int consume() throws InterruptedException {
         // Wait if buffer is empty
         while (buffer.isEmpty()) {
             System.out.println("Buffer empty. Consumer waiting...");
             wait();
         }

         // Remove item from buffer
         int value = buffer.poll();
         System.out.println("Consumed: " + value + " | Buffer size: " + buffer.size());

         // Notify producer that space is available
         notify();

         return value;
     }
 }



