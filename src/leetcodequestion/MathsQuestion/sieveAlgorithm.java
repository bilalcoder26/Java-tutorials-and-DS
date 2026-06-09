package leetcodequestion.MathsQuestion;

import java.lang.reflect.Array;
import java.util.Arrays;

//print all prime
public class sieveAlgorithm {

    public void printPrime(int num){
        boolean arr[]  = new boolean[num +1];
        Arrays.fill(arr, true);
        arr[0] = false;
        arr[1] = false;
        int sqrt = (int) Math.sqrt(num);
        for(int i=2;i<=sqrt;i++){
            if(arr[i]){
                for(int j=i*i;j<=num;j=i+j){
                    arr[j] = false;
                }
            }
        }
        for(int i=2;i<=num;i++){
            if(arr[i]){
                System.out.print(i + " ");

            }
        }

    }
    public static void main(String[] args) {
        sieveAlgorithm sa = new sieveAlgorithm();
        int num =30;
        sa.printPrime(num);

    }
}
