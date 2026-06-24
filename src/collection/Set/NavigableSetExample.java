package collection.Set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetExample {
    public static void main(String[] args) {
        NavigableSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println(numbers);              // [10, 20, 30, 40]
        System.out.println(numbers.lower(25));    // 20 (greatest element less than 25)
        System.out.println(numbers.higher(25));   // 30 (smallest element greater than 25)
        System.out.println(numbers.floor(25));    // 20 (greatest ≤ 25)
        System.out.println(numbers.ceiling(25));  // 30 (smallest ≥ 25)

        // Remove and return first/last
        System.out.println(numbers.pollFirst());  // 10
        System.out.println(numbers.pollLast());   // 40
        System.out.println(numbers);              // [20, 30]
    }
}
