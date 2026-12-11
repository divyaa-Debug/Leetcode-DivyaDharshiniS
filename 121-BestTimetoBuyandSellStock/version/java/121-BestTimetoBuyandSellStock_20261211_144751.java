// Last updated: 11/12/2026, 14:47:51
1class Solution {
2    public int maxProfit(int[] prices) {
3        int n=prices.length;
4        int min=prices[0];
5        int p=0;
6        for(int i=0;i<n;i++){
7            min=Math.min(min,prices[i]);
8            p=Math.max(p,prices[i]-min);
9        }
10        return p;
11    }
12}