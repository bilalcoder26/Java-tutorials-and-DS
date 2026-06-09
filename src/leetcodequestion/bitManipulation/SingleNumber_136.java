package leetcodequestion.bitManipulation;
//https://leetcode.com/problems/single-number/description/?envType=problem-list-v2&envId=array
/*
Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
You must implement a solution with a linear runtime complexity and use only constant extra space.

Example 1:
Input: nums = [2,2,1]
Output: 1

Example 2:
Input: nums = [4,1,2,1,2]
Output: 4

Example 3:
Input: nums = [1]

Output: 1
 */

public class SingleNumber_136 {
    static int singleNumber(int[] nums){
        int xor = 0;
        for(int num :nums){
            xor = xor ^ num;

        }
        return xor;

    }
    public static void main(String[] args) {
        int ans = singleNumber(new int[]{2,2,1});
        System.out.println(ans);
        int ans2 = singleNumber(new int[]{4,1,2,1,2});
        System.out.println(ans2);

    }
}
