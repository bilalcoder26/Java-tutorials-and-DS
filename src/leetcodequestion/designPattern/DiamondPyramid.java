package leetcodequestion.designPattern;

public class DiamondPyramid {
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){

            //space print
            for(int j=1;j<=4-i;j++){
                System.out.print(" ");
            }
            //start print
            for(int k=1;k<=(2*i)-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=3;i>=1;i--){
            //space
            for(int j=1;j<=4-i;j++){
                System.out.print(" ");

            }
            for(int k=1;k<=(2*i)-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
