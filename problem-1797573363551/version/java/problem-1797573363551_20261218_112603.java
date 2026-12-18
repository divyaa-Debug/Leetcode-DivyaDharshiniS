// Last updated: 18/12/2026, 11:26:03
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        double cs=0;
4        double ms=0;
5        for(int i=0;i<k;i++){
6            cs+=nums[i];
7        }
8        ms=cs;
9        for(int i=k;i<nums.length;i++){
10            cs+=nums[i]-nums[i-k];
11            ms=Math.max(ms,cs);
12        }
13        return ms/k;
14    }
15}