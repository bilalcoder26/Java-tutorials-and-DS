package collection.BlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable{
    private BlockingQueue<Integer> queue;
    Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run() {
        try{
            for(int i=1;i<=5;i++){
                int value = queue.take();
                System.out.println("consumer : " + value);
                Thread.sleep(1000);
            }

        }catch(InterruptedException e){

        }

    }
}
