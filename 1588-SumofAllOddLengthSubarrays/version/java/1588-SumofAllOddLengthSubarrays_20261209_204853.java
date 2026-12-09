// Last updated: 09/12/2026, 20:48:53
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int s=0,l=0,r=0;
4        for(int i=0;i<arr.length;i++){
5            l=i+1;
6            r=arr.length-i;
7            int odd=(l*r+1)/2;
8            s+=arr[i]*odd;
9        }
10        return s;
11    }
12}