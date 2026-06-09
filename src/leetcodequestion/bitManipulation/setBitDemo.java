package leetcodequestion.bitManipulation;

public class setBitDemo {
    private int setBit(int num, int k){
        return (1<<k | num);
    }

    public static void main(String[] args) {
        int k=2;
        int num=16;
        setBitDemo sb = new setBitDemo();
        int ans = sb.setBit(num,k);
        System.out.println("After setting kth bit, ans " + ans);
    }
}
