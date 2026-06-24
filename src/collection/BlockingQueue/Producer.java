package collection.BlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable{
    private BlockingQueue<Integer> queue;
    Producer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run() {
        try{
            for(int i=1;i<=5;i++){
                queue.put(i);
                System.out.println("Producer : " +  i);
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
        }

    }
}
