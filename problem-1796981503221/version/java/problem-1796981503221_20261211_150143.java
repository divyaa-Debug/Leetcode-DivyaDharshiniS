// Last updated: 11/12/2026, 15:01:43
1class Solution {
2    public void moveZeroes(int[] nums) {
3      int l=0;
4      for(int r=0;r<nums.length;r++){
5        if(nums[r]!=0){
6            int t=nums[l];
7            nums[l]=nums[r];
8            nums[r]=t;
9            l++;
10        }
11      }
12
13    }
14}