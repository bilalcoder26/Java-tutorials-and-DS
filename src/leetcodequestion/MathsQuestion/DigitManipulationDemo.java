package leetcodequestion.MathsQuestion;

public class DigitManipulationDemo {
    static int findNoOfDigitUsingFormula(int num){
        if(num == 0) return 1;
        if(num < 0){
            num = -1 * num;
        }
        return (int)Math.log10(num) +1;

    }
    static int findNoOfDigitUsingDivision(int num){
        if(num <0){
            num = -1 *num;
        }
        if(num == 0){
            return 1;
        }
        int res =0;
        while(num >0){
            num = num /10;
            res++;
        }
        return res;
    }
    static int appendNumber(int num, int digit){
        boolean isNeg = false;
        if(num <0){
            isNeg = true;
            num = -1 * num;
        }
        return isNeg ? -(num *10 + digit) : num *10 + digit;
    }

    static int addInFront(int num, int digit){
        boolean isNeg = false;
        if(num < 0){
            num = -1 * num;
            isNeg = true;

        }
        int digits = 1 ; // when num is 0
        if(num >0){
            digits = (int) (Math.log10(num) + 1);
        }

        int res = digit * (int) Math.pow(10,digits) + num;
        return  isNeg ? -res : res;
    }

    static int reverseNumber(int num){
        int res =0;
        boolean isNeg = false;
        if(num <0){
            num = -1 * num;
            isNeg = true;
        }
        while (num >0){
            int d = num % 10;
            res = res *10 +d;
            num = num /10;
        }
        return isNeg ? -res : res;
    }

    public static void main(String[] args) {
       int ans =  findNoOfDigitUsingFormula(6741);
        System.out.println("findNoOfDigitUsingFormula --> "+ ans);
        int ans2 = findNoOfDigitUsingDivision(6745);
        System.out.println("findNoOfDigitUsingDivision --> "+ ans2);
        int ans3 = appendNumber(-1000 , 7);
        System.out.println("appendNumber ---> " + ans3);
        int ans4 = addInFront(678,9);
        System.out.println("addInFront ---> "+ ans4);
        int ans5 = reverseNumber(-5678);
        System.out.println("reverseNumber ---> " + ans5);

    }
}
