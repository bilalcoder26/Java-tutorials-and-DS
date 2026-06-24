package concepts.MultiThreading;

class SharedQueue {
     private int item;
     private boolean isItemAvailable = false;

     public synchronized void consume() {
         while (!isItemAvailable) {
             try {
                 wait();  // No item available, thread waits
             } catch (InterruptedException e) {}
         }
         System.out.println("Consumed: " + item);
         isItemAvailable = false;
     }

     public synchronized void produce(int value) {
         item = value;
         isItemAvailable = true;
         System.out.println("Produced: " + value);
         notify();  // Wake up the waiting consumer
     }

    public static void main(String[] args) {
        SharedQueue sharedQueue = new SharedQueue();
        Thread Consumer = new Thread(() -> sharedQueue.consume());
        Thread Producer = new Thread(() ->  sharedQueue.produce(100));
        Consumer.start();
        Producer.start();
    }
 }
