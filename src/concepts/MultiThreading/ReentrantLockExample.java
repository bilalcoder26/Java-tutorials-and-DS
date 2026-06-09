package concepts.MultiThreading;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    //shared resource
    private int count =0;

    //creating lock object
    private ReentrantLock lock  = new ReentrantLock();
    public void increment(){
        //acquire the lock (Only one thread allowed)
        lock.lock();
        try{
            //critical section (unsafe without lock)
            count++;
        }finally {
            //always release lock (very important)
            lock.unlock();
        }
    }
    public int getCount(){
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        ReentrantLockExample counter = new ReentrantLockExample();

        Thread t1 = new Thread(() -> {
           for(int i =0; i<1000;i++){
               counter.increment();
           }
        });

        Thread t2 = new Thread(() -> {
            for(int i =0; i<1000;i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("final count: " + counter.getCount());

    }
}
