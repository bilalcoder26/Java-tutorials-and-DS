package concepts.MultiThreading;
//ek synchronization tool hai jahan multiple threads ek point pe rukte hain jab tak sab thread waha na pahunch jayein

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;


import static java.lang.Thread.sleep;

public class CyclicBarrierExample {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All thread reached barrier , let's proceed together!");
        });

        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            System.out.println(name + " is working...");
            sleep(1000);
            System.out.println(name + " waiting at barrier");
            try {
                barrier.await(); // wait here
            } catch (InterruptedException | BrokenBarrierException e) {
                e.printStackTrace();
            }
            System.out.println(name + " crossed barrier !");
        };
        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
        new Thread(task, "Thread-3").start();
    }
    private static void sleep(int ms){
        try{
            Thread.sleep(ms);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
