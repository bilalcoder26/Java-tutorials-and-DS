package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//6. **Partitioning:** Partition a list of integers into two groups: prime and non-prime.
public class PrimePartition {

    static boolean isPrime(int num){
        if(num <= 1) return false; // 0 and 1 are not prime
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num % i ==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2,3,4,5,6,7,8,9,10);
        List<Integer> primes = new ArrayList<>();
        List<Integer> nonPrimes = new ArrayList<>();

        for(int num : numbers){
            if(isPrime(num)){
                primes.add(num);
            }else{
                nonPrimes.add(num);
            }
        }
        System.out.println("prime numbers: " + primes);
        System.out.println("Non-prime numbers: " + nonPrimes);
        //using stream most asked in interview
        Map<Boolean, List<Integer>> result = numbers.stream()
                .collect(Collectors.partitioningBy(n-> isPrime(n)));
        System.out.println("result ---> " + result);

        List<Integer> primesUsingStream = result.get(true);
        List<Integer> nonPrimesUsingStream = result.get(false);

        System.out.println("prime number using stream : " + primesUsingStream);
        System.out.println("non-prime number using stream : " + nonPrimesUsingStream);
        System.out.println(Math.sqrt(4));
    }
}
