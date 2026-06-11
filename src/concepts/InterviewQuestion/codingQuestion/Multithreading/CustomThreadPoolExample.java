package concepts.InterviewQuestion.codingQuestion.Multithreading;

import java.util.concurrent.*;

// **Custom Thread Pool:** Use `ThreadPoolExecutor` to create a fixed thread pool
//    with a custom `RejectedExecutionHandler`.


import java.util.concurrent.*;

public class CustomThreadPoolExample {

    public static void main(String[] args) {

        RejectedExecutionHandler handler = (runnable, executor) -> {
            System.out.println("Task Rejected: " + runnable);
        };

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                3,
                3,
                0L,
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(2),
                handler
        );

        for (int i = 1; i <= 10; i++) {
            int taskId = i;

            executor.execute(() -> {
                System.out.println(
                        "Executing Task " + taskId +
                                " on " + Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
    }
}
