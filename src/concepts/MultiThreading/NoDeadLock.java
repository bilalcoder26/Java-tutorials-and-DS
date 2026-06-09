package concepts.MultiThreading;

public class NoDeadLock {
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {

        Runnable task = () -> {
            synchronized (lock1){
                //both thread lock in same order
                System.out.println(Thread.currentThread().getName() + " locked lock1");
                synchronized (lock2){
                    System.out.println(Thread.currentThread().getName() + " locked lock1");

                }
            }
        };

        new Thread(task).start();
        new Thread(task).start();
    }
}
