package leetcodequestion.bitManipulation;

public class swapUsingXOR {
    public void swap(int a, int b){
        System.out.println("Before swapping a: " + a + " b:  " + b );
        a = a^b;
        b = a^b;
        a = a^b;


        System.out.println("After swapping a: " + a + " b:  " + b );


    }

    public static void main(String[] args) {
        swapUsingXOR s = new swapUsingXOR();
        int a =13;
        int b=11;
        s.swap(a,b);

    }
}
