package concepts.MultiThreading;

public class TestDeadLock {
    // create two lock objects
    static  final Object lock1 = new Object();
    static  final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1){
                //Thread 1 acquired lock1
                System.out.println("Thread 1: Holding lock1");
                try{
                    Thread.sleep(100);

                }catch(InterruptedException e){

                }
            }
            System.out.println("Thread 1 : waiting for lock2");
            synchronized (lock2){
                //Thread 1 now tries to acquire lock2
                System.out.println("Thread 1: Acquired lock2");

            }

        });
        Thread t2 = new Thread(() -> {
            synchronized (lock2){
                //Thread 2 acquired lock2
                System.out.println("Thread 2: Holding lock2");
                try{
                    Thread.sleep(100);

                }catch(InterruptedException e){

                }
            }
            System.out.println("Thread 2 : waiting for lock1");
            synchronized (lock2){
                //Thread 1 now tries to acquire lock2
                System.out.println("Thread 2: Acquired lock1");

            }

        });
        t1.start();
        t2.start();
    }
}
