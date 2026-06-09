package leetcodequestion.bitManipulation;
//https://leetcode.com/problems/single-number-iii/description/?envType=problem-list-v2&envId=bit-manipulation
/*
Example 1:

Input: nums = [1,2,1,3,2,5]
Output: [3,5]
Explanation:  [5, 3] is also a valid answer.
Example 2:

Input: nums = [-1,0]
Output: [-1,0]
Example 3:

Input: nums = [0,1]
Output: [1,0]
 */

import java.util.Arrays;

public class SingleNumber3_260_M {
    static int[] singleNumber(int[]nums){
        int xor =0;
        for(int num : nums){
            xor = xor ^ num;
        }
        int rsb = xor & (-xor);
        int xorA =0;
        int xorB =0;
        for(int num : nums){
            if((num & rsb) != 0){
                xorA = xorA ^ num;
            }else{
                xorB = xorB ^ num;
            }
        }
        return new int[]{xorA, xorB};
    }
    public static void main(String[] args) {
       int[] ans = singleNumber(new int[]{1,2,1,3,2,5});
        System.out.println(Arrays.toString(ans));

    }
}
