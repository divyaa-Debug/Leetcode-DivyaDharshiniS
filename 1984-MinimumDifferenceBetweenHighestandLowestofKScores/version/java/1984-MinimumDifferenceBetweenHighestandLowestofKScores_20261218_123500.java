// Last updated: 18/12/2026, 12:35:00
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        Arrays.sort(nums);
4        int df=0;
5        int ms=nums[k-1]-nums[0];
6        for(int i=1;i+k-1<nums.length;i++){
7            df=nums[i+k-1]-nums[i];
8            if(ms>df)
9            ms=df;
10        }
11return ms;
12    }
13}