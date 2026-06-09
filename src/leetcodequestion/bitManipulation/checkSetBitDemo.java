package leetcodequestion.bitManipulation;

public class checkSetBitDemo {
    private boolean checkSetBit(int num, int k){
        return ((1<<k) & num ) != 0;
    }

    public static void main(String[] args) {
        int k=2;
        int num=13;
        checkSetBitDemo cb = new checkSetBitDemo();
        if(cb.checkSetBit(num,k)){
            System.out.println("Kth bit of " + num + " was set ,k = " + k);
        }else{
            System.out.println("Kth bit of " + num + " was not set ,k = " + k);
        }
    }
}
