package leetcodequestion.MathsQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintAllDivisor {
    static int[] printAllDivisorBF(int num){
        if(num <0) return new int[]{};
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<=num;i++){
            if(num % i == 0){
                result.add(i);
            }
        }
        // if you use stream
        //return result.stream().mapToInt(i -> i).toArray();
        int[] array = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            array[i] = result.get(i);
        }
        return array;

    }
    public void printDivisor(int num){
        int sqrt = (int)Math.sqrt(num);
        for(int i=1;i<=sqrt;i++){
            if(num % i == 0){
                System.out.print(i + " ");
                if(num/i != i){
                    System.out.print(num/i + " ");
                }

            }
        }
    }

    public static void main(String[] args) {
        int[] ans = printAllDivisorBF(36);
        System.out.println(Arrays.toString(ans));
        PrintAllDivisor pd = new PrintAllDivisor();
        pd.printDivisor(36);
        System.out.println("che" + (int)Math.sqrt(19));
    }
}
