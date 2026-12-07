// Last updated: 07/12/2026, 21:25:12
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3        
4        PriorityQueue<Integer> pq = new PriorityQueue<>();
5        for(int i:nums){
6            pq.add(i);
7            if(pq.size()>k){
8                pq.poll();
9            }
10        }
11        return pq.peek();
12    }
13}