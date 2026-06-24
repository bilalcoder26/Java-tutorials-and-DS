package leetcodequestion.arrayquestion;
/*
arr1 = {1,3,5,7}
arr2 = {2,4,6,8}

Output:
{1,2,3,4,5,6,7,8}
 */

import java.util.Arrays;

public class MergeSortedArrays {
    static int[] mergeSortedArray(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int[] result = new int[m+n];
        int i=0,j=0,k=0;
        while(i<n && j<m){
            if(arr1[i] <= arr2[j]){
                result[k++] = arr1[i++];
            }else{
                result[k++] = arr2[j++];
            }

        }
        //remaining element of n
        while(i<n){
            result[k++] = arr1[i++];
        }
        // remaining element of m

        while(j<m){
            result[k++] = arr2[j++];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] ans = mergeSortedArray(new int[]{1,3,5,7}, new int[]{2,4,6,8});
        System.out.println(Arrays.toString(ans));
    }
}
