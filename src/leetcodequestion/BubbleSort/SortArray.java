package leetcodequestion.BubbleSort;

import java.util.Arrays;

//o(n2)
public class SortArray {
    static int[] sortArray(int[] arr){
        for(int i=0;i< arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j +1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[]ans = sortArray(new int[]{5,2,8,9,3,1});
        System.out.println(Arrays.toString(ans));

    }
}
