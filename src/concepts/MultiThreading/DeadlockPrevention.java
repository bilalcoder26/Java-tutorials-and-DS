package concepts.MultiThreading;

//## ✅ **Solution 1: Break Circular Wait with Resource Ordering**

public class DeadlockPrevention {
    private static final Object RESOURCE_A = new Object();
    private static final Object RESOURCE_B = new Object();

    // Assign numeric order: A=1, B=2
    private static final int ORDER_A = 1;
    private static final int ORDER_B = 2;

    // Helper to acquire locks in order
    private static void acquireLocks(Object r1, int order1, Object r2, int order2) {
        if (order1 < order2) {
            synchronized (r1) {
                System.out.println(Thread.currentThread().getName() + ": Locked " + r1);
                synchronized (r2) {
                    System.out.println(Thread.currentThread().getName() + ": Locked " + r2);
                }
            }
        } else {
            synchronized (r2) {
                System.out.println(Thread.currentThread().getName() + ": Locked " + r2);
                synchronized (r1) {
                    System.out.println(Thread.currentThread().getName() + ": Locked " + r1);
                }
            }
        }
    }
    public static void main(String[] args) {
        // Both threads now acquire locks in same order (A then B)
        Thread t1 = new Thread(() -> acquireLocks(RESOURCE_A, ORDER_A, RESOURCE_B, ORDER_B), "Thread-1");
        Thread t2 = new Thread(() -> acquireLocks(RESOURCE_A, ORDER_A, RESOURCE_B, ORDER_B), "Thread-2");

        t1.start();
        t2.start();
    }
}
