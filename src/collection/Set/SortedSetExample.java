package collection.Set;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetExample {
    public static void main(String[] args) {
        SortedSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(20);
        numbers.add(15);

        System.out.println(numbers);           // [5, 10, 15, 20]
        System.out.println(numbers.first());   // 5
        System.out.println(numbers.last());    // 20

        // Elements less than 15
        System.out.println(numbers.headSet(15));  // [5, 10]

        // Elements greater than or equal to 10
        System.out.println(numbers.tailSet(10));  // [10, 15, 20]

        // Elements between 5 and 15 (5 inclusive, 15 exclusive)
        System.out.println(numbers.subSet(5, 15)); // [5, 10]
    }
}
