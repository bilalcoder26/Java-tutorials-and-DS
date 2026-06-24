package interveiwQuestion;

public class CountDigit {
    public static void main(String[] args) {
        long number = 8800887018L;
        int count =0;
        while(number != 0){
            number = number /10; // remove the last digit
            count++;
        }
        System.out.println("Total digits : " + count);
    }
}
