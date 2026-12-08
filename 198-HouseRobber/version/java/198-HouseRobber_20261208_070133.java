// Last updated: 08/12/2026, 07:01:33
1class Solution {
2    public int rob(int[] nums) {
3        int s=0;
4        int ss=0;
5        for(int i=0;i<nums.length;i++){
6              int ns=ss+nums[i];
7              int newss=Math.max(s,ss);
8              s=ns;
9              ss=newss;}
10              return Math.max(s,ss);
11
12    }
13}