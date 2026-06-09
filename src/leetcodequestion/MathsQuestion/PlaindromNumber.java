package leetcodequestion.MathsQuestion;

public class PlaindromNumber {
    public boolean isPlaindromeNumber(int num){
        int copy = num;
        int res = 0;

        while(num >0){
            int digit = num % 10;
            res = res * 10 + digit;
            num = num/10;
        }

        return copy == res;

    }

    public static void main(String[] args) {
        PlaindromNumber pn = new PlaindromNumber();
        int num = 121;
        System.out.println("is " + num + " is plaindrome ? " + pn.isPlaindromeNumber(num));

    }

}
