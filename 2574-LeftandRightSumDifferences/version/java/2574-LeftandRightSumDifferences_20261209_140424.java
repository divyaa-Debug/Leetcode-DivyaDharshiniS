// Last updated: 09/12/2026, 14:04:24
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int n=nums.length;
4        int s1=0;
5        int s2=0;
6        int a1[]=new int[n];
7        int a2[]=new int[n];
8        for(int i=0;i<n;i++){
9            a1[i]+=s1;
10            s1+=nums[i];
11        }
12        for(int i=n-1;i>=0;i--){
13            a2[i]+=s2;
14            s2+=nums[i];
15        }
16        for(int i=0;i<n;i++){
17            nums[i]=Math.abs(a1[i]-a2[i]);
18        }
19        return nums;
20    }
21}