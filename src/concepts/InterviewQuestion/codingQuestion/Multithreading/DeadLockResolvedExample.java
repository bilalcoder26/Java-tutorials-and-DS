package concepts.InterviewQuestion.codingQuestion.Multithreading;
//13. **Deadlock Simulation:** Write a code snippet that consistently results in a deadlock between two threads.
public class DeadLockResolvedExample {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();
    private static  void acquireLocks(Object firstLock, Object secondLock, String threadName){
        synchronized (firstLock){
            System.out.println(threadName + " acquired firstLock");
            try{
                Thread.sleep(100);

            }catch (InterruptedException e){
                Thread.currentThread().interrupt();

            }
            synchronized (secondLock){
                System.out.println(threadName + " acquired secondLock");
            }
        }

    }

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            acquireLocks(lock1,lock2,"Thread 1");
        });
        Thread t2 = new Thread(()->{
            acquireLocks(lock1,lock2,"Thread 2");
        });
        t1.start();
        t2.start();
    }
}
