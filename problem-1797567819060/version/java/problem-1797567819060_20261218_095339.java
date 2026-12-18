// Last updated: 18/12/2026, 09:53:39
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3        List<Integer> list=new ArrayList<>();
4        for(int i=0;i<nums1.length;i++){
5            for(int j=0;j<nums2.length;j++){
6                if(nums1[i]==nums2[j]){
7                list.add(nums1[i]);
8                nums2[j]=-1;
9                break;
10                }
11            }
12        }
13        int r[]=new int[list.size()];
14        int i=0;
15        for(int n:list)
16        r[i++]=n;
17        return r;
18    }
19}