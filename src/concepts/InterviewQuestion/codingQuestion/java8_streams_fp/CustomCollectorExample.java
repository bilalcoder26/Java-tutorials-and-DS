package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.stream.Collector;
import java.util.stream.Stream;

//8. **Custom Collector:** Implement a custom collector that calculates the arithmetic mean of a stream of Doubles.
public class CustomCollectorExample {

    //helper class to store sum and count

    static class AvgContainer{
        double sum =0;
        long count =0;
    }

    public static void main(String[] args) {
        double mean = Stream.of(10.0,20.0,30.0,40.0)
                .collect(Collector.of(
                        AvgContainer::new, //supplier
                        (acc, value) -> {
                            acc.sum += value; // accumaltor
                            acc.count++;
                        },
                        (acc1, acc2) -> {
                            acc1.sum += acc2.sum;
                            acc1.count += acc2.count; // combiner
                            return acc1;
                        },
                        acc -> acc.sum/acc.count   //finisher
                ));
        System.out.println("Mean : " + mean);
    }
}
