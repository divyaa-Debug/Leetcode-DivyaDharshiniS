// Last updated: 14/12/2026, 11:23:23
1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3        int n=nums.length;
4        int l=0;
5        int r=n-1;
6        while(l<r){
7            if(nums[l]%2==0)
8            l++;
9            else if(nums[r]%2!=0)
10            r--;
11            else{
12                int t=nums[l];
13                nums[l]=nums[r];
14                nums[r]=t;
15                l++;
16                r--;
17            }
18        }
19            return nums;
20        
21    }
22}