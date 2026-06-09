package leetcodequestion.bitManipulation;
//https://leetcode.com/problems/minimum-bit-flips-to-convert-number/?envType=problem-list-v2&envId=bit-manipulation

public class MinBitFlips_2220_E {
   static int minBitFlips(int start, int goal){
       int xor = start ^ goal;
       int count =0;
       while (xor > 0){
           xor = xor & (xor-1);
           count++;
       }
       return count;
   }
}
