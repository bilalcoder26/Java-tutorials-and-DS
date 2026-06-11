package concepts.InterviewQuestion.codingQuestion.Multithreading;
//18. **CompletableFuture:** Run two independent tasks asynchronously and combine their results once both are finished.

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {
        //Task1
        CompletableFuture<Integer> task1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1 is running...");
            sleep(2000);
            return 10;
        });

        //Task2
        CompletableFuture<Integer> task2 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 2 is running...");
            sleep(3000);
            return 20;
        });

        //combine both results
        CompletableFuture<Integer> result = task1.thenCombine(task2,
                (res1,res2) -> res1 + res2);
        //get Final result

        System.out.println("Final Result: " + result.join());
    }

    public static void sleep(int ms) {
        try{
            Thread.sleep(ms);

        }catch (InterruptedException e){
            Thread.currentThread().interrupt();

        }

    }
}
