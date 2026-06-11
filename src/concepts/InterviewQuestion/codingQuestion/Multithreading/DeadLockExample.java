package concepts.InterviewQuestion.codingQuestion.Multithreading;

//13. **Deadlock Simulation:** Write a code snippet that consistently results in a deadlock between two threads.
public class DeadLockExample {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1){
                System.out.println("Thread 1 acquired lock1");
            }
            try{
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized (lock2){
                System.out.println("Thread 1 acquired lock2");
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2){
                System.out.println("Thread 2 acquired lock1");
            }
            try{
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized (lock1){
                System.out.println("Thread 2 acquired lock1");
            }
        });
        t1.start();
        t2.start();
    }
}
