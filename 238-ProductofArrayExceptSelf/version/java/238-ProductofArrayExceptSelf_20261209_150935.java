// Last updated: 09/12/2026, 15:09:35
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3         int n=nums.length;
4         int a[]=new int[n];
5         a[0]=1;
6         for(int i=1;i<n;i++){
7            a[i]=a[i-1]*nums[i-1];
8         }
9         int sp=1;
10         for(int i=n-1;i>=0;i--){
11            a[i]=a[i]*sp;
12            sp*=nums[i];
13         }
14         return a;
15    }
16}