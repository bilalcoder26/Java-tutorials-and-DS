package leetcodequestion.bitManipulation;
//https://leetcode.com/problems/single-number-ii/?envType=problem-list-v2&envId=bit-manipulation
/*
Example 1:

Input: nums = [2,2,3,2]
Output: 3
Example 2:

Input: nums = [0,1,0,1,0,1,99]
Output: 99
 */

public class SingleNumber2_137_M {
    static int singleNumber(int[] nums) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            int bitCount = 0;
            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    bitCount++;
                }
            }
            if (bitCount % 3 != 0) {
                res |= (1 << i);  // Set the ith bit
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int ans = singleNumber(new int[]{2,2,3,2});
        System.out.println(ans);

    }
}
