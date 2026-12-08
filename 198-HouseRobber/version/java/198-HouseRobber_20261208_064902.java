// Last updated: 08/12/2026, 06:49:02
1class Solution {
2    public int rob(int[] nums) {
3        int rob = 0;
4        int norob = 0;
5        for (int i = 0; i < nums.length; i ++) {
6            int newRob = norob + nums[i];
7            int newNoRob = Math.max(norob, rob);
8            rob = newRob;
9            norob = newNoRob;
10        }
11        return Math.max(rob, norob);
12    }
13}