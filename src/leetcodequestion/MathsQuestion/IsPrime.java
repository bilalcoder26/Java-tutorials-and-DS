package leetcodequestion.MathsQuestion;

public class IsPrime {
    public boolean isPrimeBF(int num) {
        if (num <= 1) return false;

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
    public boolean isPrime(int num){
        if(num <=1) return false;
        if (num == 2) return true;
        int sqrt = (int) Math.sqrt(num);
        for(int i=2;i<=sqrt;i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
    public boolean isPrimeOptimized(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        IsPrime pn  = new IsPrime();
        System.out.println(
                pn.isPrime(8)

        );
    }
}
