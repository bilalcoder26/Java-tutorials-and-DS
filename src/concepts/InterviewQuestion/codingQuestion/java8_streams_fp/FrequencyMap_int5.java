package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.Map;
import java.util.stream.Collectors;

//**Frequency Map:** Find the frequency of each character in a string using Streams.
public class FrequencyMap_int5 {
    public static void main(String[] args) {
        String str = "hello";
//        System.out.println(str.chars());
//        str.chars().forEach(System.out::println);
        Map<Character, Long>frequencyMap =
                // step1: IntStream of ASCII
                str.chars()
                        .mapToObj(c->(char)c) // step2 : convert int -> char
                        .collect(Collectors.groupingBy(
                                c->c,       // step3: group by character
                                Collectors.counting() // step4: count occurrences
                        ));

        System.out.println(frequencyMap);
    }

}
