// Last updated: 09/12/2026, 21:03:33
1class Solution {
2    public int maxProduct(int[] nums) {
3        int cs=0;
4        int ms=0 ;
5        int cmin=0;
6        for(int i=0;i<nums.length;i++){
7            if(nums.length==1) return nums[i];
8            if (nums[i] < 0) {
9                int temp = cs;
10                cs = cmin;
11                cmin = temp;
12            }
13            cs=Math.max(nums[i],cs*nums[i]);
14            cmin = Math.min(nums[i], cmin * nums[i]);
15            ms=Math.max(cs,ms);
16        }
17        return ms;
18    }
19}