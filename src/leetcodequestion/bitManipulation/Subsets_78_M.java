package leetcodequestion.bitManipulation;
//https://leetcode.com/problems/subsets/description/?envType=problem-list-v2&envId=bit-manipulation
/*
Example 1:

Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
Example 2:

Input: nums = [0]
Output: [[],[0]]
 */

import java.util.ArrayList;
import java.util.List;

public class Subsets_78_M {
    static List<List<Integer>>subsets(int[]nums){
        List<List<Integer>> res = new ArrayList<>();
        int len = nums.length;
        int subsets = 1 <<len;
        for (int i=0;i<subsets;i++){
            List<Integer> list = new ArrayList<>();
            for(int j=0;j<len;j++){
                if((i & (i<<j)) != 0){
                    list.add(nums[j]);
                }
            }
            res.add(list);
        }
        return res;

    }
    public static void main(String[] args) {
        List<List<Integer>> ans =subsets(new int[]{1,2,3});
        System.out.println(ans);

    }
}
