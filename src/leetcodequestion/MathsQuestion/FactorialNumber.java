package leetcodequestion.MathsQuestion;

public class FactorialNumber {
    static int findFactorial(int num){
        if(num<=0) return 1;
        int res = 1;
        for(int i=num;i>1;i--){
            res = res *i;
        }
        return res;
    }
    public static void main(String[] args) {
        int ans = findFactorial(5);
        System.out.println(ans);

    }
}
