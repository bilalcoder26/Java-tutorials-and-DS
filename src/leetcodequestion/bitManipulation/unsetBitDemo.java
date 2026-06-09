package leetcodequestion.bitManipulation;

public class unsetBitDemo {
    private int unsetBit(int num, int k){
        return (~(1<<k) & num);

    }

    public static void main(String[] args) {
        int k=2;
        int num=13;
        unsetBitDemo ub = new unsetBitDemo();
        int ans = ub.unsetBit(num,k);
        System.out.println("After unsetting Kth bit, res " + ans);

    }
}
