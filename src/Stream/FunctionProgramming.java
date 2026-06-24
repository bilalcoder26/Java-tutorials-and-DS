package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionProgramming {
    public static void main(String[] args) {
//        Traditional (Imperative) way:**
     List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        for (String name : names) {
            if (name.startsWith("A")) {
                System.out.println(name);
            }
        }
        //Functional way (Java 8+):**
        names.stream()
                .filter(name -> name.startsWith("C"))
                .forEach(System.out::println);
        names.stream()
                .filter(name -> name.startsWith("C"))
                .map(String::toUpperCase)
                .forEach(System.out::println);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> result = numbers.stream()
                    .filter(num -> num %2 ==0)
                    .map(num -> num *2)
                    .collect(Collectors.toList());

        System.out.println("result --> " + result);
    }
}
