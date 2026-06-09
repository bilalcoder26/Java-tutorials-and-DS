package leetcodequestion.MathsQuestion;

import java.util.ArrayList;

public class SmallestPrimeFactores {
    private ArrayList<Integer> findallSPF(int num){
        ArrayList<Integer> res = new ArrayList<>();
        int prime[] = new int[num +1];
        for(int i=2;i<=num;i++){
            prime[i] = i;
        }
        int sqrt = (int) Math.sqrt(num);
        for(int i=2;i<=sqrt;i++){
            if(prime[i] == i){
                for(int j=i*i;j<=num;j=i+j){
                    if(prime[j] == j){
                        prime[j] = i;
                    }
                }
            }
        }
        for(int i=2;i<=num;i++){
            res.add(prime[i]);
        }
        return  res;

    }
    public static void main(String[] args) {
        SmallestPrimeFactores sd = new SmallestPrimeFactores();
        ArrayList<Integer> res = sd.findallSPF(30);
        System.out.println(res);

    }
}
