package leetcodequestion.bitManipulation;

public class ToggleBitDemo {
    private int toggleBit(int num, int k){
        return ((1<<k) ^ num);
    }

    public static void main(String[] args) {
        int k =2;
        int num =13;
        ToggleBitDemo tb = new ToggleBitDemo();
        int res = tb.toggleBit(num,k);
        System.out.println("after toggling kth bit res " + res);
    }
}
