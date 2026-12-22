// Last updated: 22/12/2026, 11:23:01
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        Stack<Integer> st=new Stack<>();
4        HashMap<Integer,Integer> map=new HashMap<>();
5        for(int i=nums2.length-1;i>=0;i--){
6            while(!st.isEmpty()&& st.peek()<=nums2[i]){
7                st.pop();
8            }
9            if(st.isEmpty()){
10            map.put(nums2[i],-1);
11             }
12            else{
13                map.put(nums2[i],st.peek());
14            }
15            st.push(nums2[i]);
16        }
17        int arr[]=new int[nums1.length];
18        for(int i=0;i<nums1.length;i++){
19            arr[i]=map.get(nums1[i]);
20        }
21        return arr;
22    }
23}