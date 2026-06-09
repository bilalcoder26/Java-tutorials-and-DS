package concepts.InterviewQuestion.codingQuestion.Multithreading;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
// **Producer-Consumer:** Implement a classic Producer-Consumer problem using `BlockingQueue`.
public class ProducerConsumerUsingBlockingQueue {
    public static void main(String[] args) {
        //create a BlockingQueue with 5 capacity
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        //producer
        Runnable producer = () -> {
            try{
                for(int i=0;i<=10;i++){
                    queue.put(i); // add item to queue
                    // if queue is full --> producer will wait
                    System.out.println("Producer : " + i);
                    Thread.sleep(500);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        //consumer

        Runnable consumer = () -> {
            try{
                while(true){ //inifinte loop keep consuming
                    int value = queue.take(); // take item from queue
                    //if queue is Empty --> consumer will wait
                    System.out.println("Consumed : " + value);
                    Thread.sleep(1000);
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        };

        new Thread(producer).start();
        new Thread(consumer).start();

    }
}
