// Last updated: 08/12/2026, 12:06:02
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set=new HashSet<>();
4        for(int i=0;i<nums.length;i++){
5if(set.contains(nums[i])){
6    return true;
7}
8set.add(nums[i]);
9
10        }
11        return false;
12    }
13}