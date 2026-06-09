package leetcodequestion.MathsQuestion;

public class FindOddEven {
    public void findOddEven(int num){
        if(num % 2 == 0){
            System.out.println(num +  " is Even");
        }else{
            System.out.println(num + "  is odd");
        }


    }

    public static void main(String[] args) {
        FindOddEven oe = new FindOddEven();
        oe.findOddEven(9);

    }
}
