// Last updated: 21/12/2026, 10:35:51
1/*
2// Definition for a Node.
3class Node {
4    int val;
5    Node next;
6    Node random;
7
8    public Node(int val) {
9        this.val = val;
10        this.next = null;
11        this.random = null;
12    }
13}
14*/
15
16class Solution {
17    public Node copyRandomList(Node head) {
18        if (head == null) return null;
19        HashMap<Node,Node> map=new HashMap<>();
20        Node t=head;
21        while(t!=null){
22            map.put(t,new Node(t.val));
23            t=t.next;
24        }
25        t=head;
26        while(t!=null){
27            Node copy=map.get(t);
28            copy.next=map.get(t.next);
29            copy.random=map.get(t.random);
30            t=t.next;
31        }
32return map.get(head);
33    }
34}