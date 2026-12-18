// Last updated: 18/12/2026, 09:40:30
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3      HashSet<Integer> set=new HashSet<>();
4      for(int i=0;i<nums1.length;i++){
5        for(int j=0;j<nums2.length;j++){
6            if(nums1[i]==nums2[j])
7            set.add(nums1[i]);
8        }
9      }
10    int r[]=new int[set.size()];
11    int i=0;
12    for(int n:set)
13    r[i++]=n;
14      return r;
15    }
16}