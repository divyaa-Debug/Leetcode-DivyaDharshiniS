// Last updated: 14/12/2026, 09:27:17
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int n=nums.length;
4       int a[]=new int[n];
5       int l=0;
6       int r=n-1;
7       int index=n-1;
8       while(l<=r){
9        int lt=nums[l]*nums[l];
10        int rt=nums[r]*nums[r];
11        if(lt>rt){
12            a[index]=lt;
13            l++;
14        }
15        else{
16            a[index]=rt;
17            r--;
18        }
19        index--;
20       }
21return a;
22    }
23}