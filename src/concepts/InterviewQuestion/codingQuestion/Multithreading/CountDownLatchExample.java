package concepts.InterviewQuestion.codingQuestion.Multithreading;
//13. **Deadlock Simulation:** Write a code snippet that consistently results in a deadlock between two threads.

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
    public static void main(String[] args) throws InterruptedException {
        //step 1 create latch with count =3;
        CountDownLatch latch = new CountDownLatch(3);
        //step2: worker threads
        Runnable worker =() -> {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " is Initializing...");

            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(threadName + " finished initialization ");
            latch.countDown();
        };
        //step3: start 3 worker
        new Thread(worker, "worker-1").start();
        new Thread(worker, "worker-2").start();
        new Thread(worker, "worker-3").start();
        //step4: Main thread waits
        System.out.println("Main thread waiting...");
        latch.await();// wait here

        //step 5 : After all worker done
        System.out.println("All worker initialized, main thread continues...");
    }
}
