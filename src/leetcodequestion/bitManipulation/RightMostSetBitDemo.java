package leetcodequestion.bitManipulation;

public class RightMostSetBitDemo {
    private int rightMostSetBit(int num){
        return (num & -num);
    }

    public static void main(String[] args) {
        RightMostSetBitDemo rm = new RightMostSetBitDemo();
        int num =12;
        int res = rm.rightMostSetBit(num);
        System.out.println("res with only right most bit of " + num +" is " + res);
    }
}
