package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//*Parallel Streams:** Write a snippet to process a large dataset in parallel and
//    explain when it might actually be slower than a sequential stream.
public class ParallelExample {

    public static void main(String[] args) {
        List<Integer> data = IntStream.range(1, 1_000_000)
                .boxed()
                .collect(Collectors.toList());
        //parallel processing
        long sum = data.parallelStream()
                .filter(n-> n%2 ==0)
                .mapToLong(n->n*n)
                .sum();
        System.out.println("sum : " + sum);
    }
    // parallelStream() --> Data ko multiple threads me process karta hai
    // forkJoinPool(common pool) use hota hai
}
