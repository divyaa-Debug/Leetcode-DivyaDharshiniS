// Last updated: 14/12/2026, 11:51:06
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode(int x) {
7 *         val = x;
8 *         next = null;
9 *     }
10 * }
11 */
12public class Solution {
13    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
14        ListNode a=headA;
15        ListNode b=headB;
16        while(a!=b){
17            if(a==null)
18            a=headB;
19            else
20            a=a.next;
21            if(b==null)
22            b=headA;
23            else
24            b=b.next;
25        }
26        return a;
27    }
28}