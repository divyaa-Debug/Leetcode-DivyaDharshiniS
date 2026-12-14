// Last updated: 14/12/2026, 11:11:12
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public boolean isPalindrome(ListNode head) {
13        List<Integer> list=new ArrayList<>();
14        while(head!=null){
15            list.add(head.val);
16            head=head.next;
17        }
18        int l=0;
19        int r=list.size()-1;
20        while(l<r){
21            if(list.get(l)!=list.get(r))
22            return false;
23            l++;
24            r--;
25        }
26        return true;
27    }
28}