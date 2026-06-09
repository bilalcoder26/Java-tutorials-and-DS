package leetcodequestion.MathsQuestion;

import java.util.*;

public class DivisorOptimizer {

    // Optimized O(√n) solution
    static int[] findAllDivisorsOptimized(int num) {
        if (num < 0) return new int[]{};
        if (num == 0) return new int[]{};

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                result.add(i);  // Add divisor i

                // Add the paired divisor if different
                if (i != num / i) {
                    result.add(num / i);
                }
            }
        }

        Collections.sort(result);  // Optional: sort for ordered output
        return result.stream().mapToInt(x -> x).toArray();
    }

    // For comparison - brute force O(n)
    static int[] findAllDivisorsBruteForce(int num) {
        if (num < 0) return new int[]{};

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                result.add(i);
            }
        }
        return result.stream().mapToInt(x -> x).toArray();
    }

    public static void main(String[] args) {
        int num = 100;

        // Test optimized version
        int[] divisors = findAllDivisorsOptimized(num);
        System.out.println("Divisors of " + num + ": " + Arrays.toString(divisors));

        // Performance comparison for large number
        long startTime, endTime;

        num = 10000000;  // 10 million

        startTime = System.nanoTime();
        findAllDivisorsBruteForce(num);
        endTime = System.nanoTime();
        System.out.println("Brute Force time: " + (endTime - startTime)/1000000 + "ms");

        startTime = System.nanoTime();
        findAllDivisorsOptimized(num);
        endTime = System.nanoTime();
        System.out.println("Optimized time: " + (endTime - startTime)/1000000 + "ms");
    }
}
