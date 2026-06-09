package leetcodequestion.MathsQuestion;

public class ExponentNumber {
    public void findPower(int a, int b){
        boolean isNeg = false;
        if(b<0){
            b = -1 * b;
            isNeg = true;
        }
        double res = 1;
        for(int i=0;i<b;i++){
            res = res *a;
        }
        if(isNeg){
            res = 1/res;
        }
        System.out.println("power is : " + res);
    }
    public void fastFindPower(int a, int b){
        boolean isNeg = false;
        if(b<0){
            b = -1 *b;
            isNeg = true;
        }
        double res = 1.0;
        while(b >0){
            if(b%2 !=0){
                res = res * a;
                b--;
            }
            b = b/2;
            a = a*a;
        }
        if(isNeg){
            res = 1/res;
        }
        System.out.println("fastPower ---> " + res);
    }

    public static void main(String[] args) {
        ExponentNumber ex = new ExponentNumber();
        ex.findPower(2, 4);
        ex.fastFindPower(2,4);
    }
}
