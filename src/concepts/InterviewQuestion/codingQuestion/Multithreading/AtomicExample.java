package concepts.InterviewQuestion.codingQuestion.Multithreading;

import java.util.concurrent.atomic.AtomicInteger;

// **Atomic Operations:** Demonstrate why `i++` is not thread-safe and fix it using `AtomicInteger`.
public class AtomicExample {
    private static AtomicInteger counter = new AtomicInteger(0);
    private static void increment(){
        for(int i=0;i<100000;i++){
            counter.incrementAndGet(); // threadsafe
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> increment());
        Thread t2 = new Thread(() -> increment());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final counter : " + counter.get());
    }
}
