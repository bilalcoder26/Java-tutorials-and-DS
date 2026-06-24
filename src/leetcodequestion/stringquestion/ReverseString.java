package leetcodequestion.stringquestion;

public class ReverseString {
    static String reverseStringBF(String str){
        String reversed ="";
        for(int i=str.length()-1;i>=0;i--){
            reversed = reversed + str.charAt(i);
        }
        return reversed;
    }
    //optimized
    static  String reverseStringUsingChar(String str){
        char[] result = new char[str.length()];
        int index =0;
        for(int i=str.length()-1;i>=0;i--){
            result[index++] = str.charAt(i);
        }
        return new String(result);
    }
    //best approach
    static  String reverseStringTwoPointer(String str){
        char[] chArr = str.toCharArray();
        int left =0;
        int right = str.length()-1;
        while(left< right){
            char temp = chArr[left];
            chArr[left] = chArr[right];
            chArr[right] = temp;
            left++;
            right--;

        }
        return new String(chArr);
    }

    public static void main(String[] args) {
        String ans = reverseStringBF("Hello WORLD");
        System.out.println(ans);
        String ans2 = reverseStringUsingChar("HELLO");
        System.out.println(ans2);
        String ans3 = reverseStringTwoPointer("Hellojji");
        System.out.println(ans3);


    }
}
