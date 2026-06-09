package leetcodequestion.designPattern;

public class MirroredPattern {
    public static void main(String[] args) {
        for(int i=1;i<4;i++){
            //space
            for(int j=1;j<(4-i);j++){
                System.out.print(" ");
            }
            //print start
            for(int k=1;k<=i;k++){
                System.out.print("*");

            }
            System.out.println();
        }
    }
}
