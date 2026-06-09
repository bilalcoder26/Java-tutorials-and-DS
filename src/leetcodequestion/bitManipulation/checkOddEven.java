package leetcodequestion.bitManipulation;

public class checkOddEven {
    public  boolean isEven(int num){

        return (num & 1) == 0;
    }

    public static void main(String[] args) {
        checkOddEven o = new checkOddEven();
        String ans = o.isEven(10) ? "Even " : "odd";
        System.out.println(ans);
    }
}
