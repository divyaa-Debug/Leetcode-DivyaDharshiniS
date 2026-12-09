// Last updated: 09/12/2026, 13:47:46
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int ls=0;
4        int rs=0;
5        int s=0;
6        int n[]=new int[nums.length];
7        for(int i=0;i<nums.length;i++){
8            s+=nums[i];
9            n[i]=s;
10        }
11            for(int i=0;i<nums.length;i++){
12                rs=s-n[i];
13                if(ls==rs){
14                    return i;
15                }
16                ls+=nums[i];
17           }
18           return -1;
19    }
20}