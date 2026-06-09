package leetcodequestion.MathsQuestion;

import java.util.ArrayList;
import java.util.Arrays;

public class PrimeFactores {
    private ArrayList<Integer> findUniquePrimeFactor(int num){
            ArrayList<Integer> res = new ArrayList<>();
            for(int i=2;i<=Math.sqrt(num); i++){
                if(num % i ==0){
                    res.add(i);
                    while(num % i ==0){
                        num = num/i;
                    }
                }
            }
            if(num>1){
                res.add(num);
            }
            return res;

    }
    private ArrayList<Integer> findAllPrimeFactor(int num){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=2;i<=Math.sqrt(num); i++){
                while(num % i ==0){
                    num = num/i;
                    res.add(i);

                }
            }
        if(num>1){
            res.add(num);
        }
        return res;

    }
    public static void main(String[] args) {
        PrimeFactores pf  = new PrimeFactores();
        ArrayList<Integer> res = pf.findUniquePrimeFactor(60);
        System.out.println(res);
        ArrayList<Integer> res2 = pf.findAllPrimeFactor(60);
        System.out.println(res2);




    }
}
