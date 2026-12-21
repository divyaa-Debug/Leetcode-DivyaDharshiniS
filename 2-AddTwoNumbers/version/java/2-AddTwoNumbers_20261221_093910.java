// Last updated: 21/12/2026, 09:39:10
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
12    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
13        ListNode d=new ListNode(0);
14        ListNode ct=d;
15        int c=0;
16
17        while(l1!=null||l2!=null||c!=0){
18            int s=c;
19            if(l1!=null){
20                s+=l1.val;
21                l1=l1.next;
22            }
23            if(l2!=null){
24                s+=l2.val;
25                l2=l2.next;
26            }
27            c=s/10;
28            ct.next=new ListNode(s%10);
29            ct=ct.next;
30        }
31        return d.next;
32    }
33}