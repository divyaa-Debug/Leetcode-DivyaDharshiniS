// Last updated: 11/12/2026, 15:07:38
1class Solution {
2    public int singleNumber(int[] nums) {
3        int s=0;
4        for(int i=0;i<nums.length;i++){
5            s^=nums[i];
6        }
7        return s;
8    }
9}