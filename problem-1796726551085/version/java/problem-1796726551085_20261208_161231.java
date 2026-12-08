// Last updated: 08/12/2026, 16:12:31
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n=nums.length;
4        k=k%n;
5        rotate(nums,0,n-1);
6        rotate(nums,0,k-1);
7        rotate(nums,k,n-1);
8    }
9    public void rotate(int []n,int l,int r){
10        while(l<r){
11            int t=n[l];
12            n[l]=n[r];
13            n[r]=t;
14            l++;
15            r--;
16        }
17    }
18}