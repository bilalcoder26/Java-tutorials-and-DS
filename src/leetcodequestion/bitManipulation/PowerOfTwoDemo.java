package leetcodequestion.bitManipulation;

public class PowerOfTwoDemo {
    private boolean isPowerOfTwo(int num){
        //odd- num  -> x
        if((num & 1) !=0){
            return false;
        }
        return ((num & num-1) == 0);

    }

    public static void main(String[] args) {
        PowerOfTwoDemo pt = new PowerOfTwoDemo();
        int num =16;
        boolean ans = pt.isPowerOfTwo(num);
        System.out.println("is " + num + " power of 2 " + ans);
    }
}
