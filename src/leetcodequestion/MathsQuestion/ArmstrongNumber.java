package leetcodequestion.MathsQuestion;

public class ArmstrongNumber {
    public boolean isArmStrongNumber(int num){
        if(num < 0) return false;
        int res =0;
        int copy = num;
        int digits = (int) (Math.log10(num) + 1);
        System.out.println("digits -->" + digits);
        while(num >0){
            int d = num % 10;
            res = res + (int)Math.pow(d,digits);
            num = num/10;

        }
        return (copy == res);
    }

    public static void main(String[] args) {
        ArmstrongNumber AN = new ArmstrongNumber();
        int num = 153;
        System.out.println("Is " + num + " is armstrong number ? " + AN.isArmStrongNumber(num));
        System.out.println(Math.log10(num) + 1);

    }

}
