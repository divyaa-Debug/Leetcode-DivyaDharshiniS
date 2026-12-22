// Last updated: 22/12/2026, 10:12:11
1class MyQueue {
2Stack<Integer> s1;
3Stack<Integer> s2;
4    public MyQueue() {
5        s1=new Stack<>();
6        s2=new Stack<>();
7    }
8    
9    public void push(int x) {
10        s1.push(x);
11    }
12    
13    public int pop() {
14        if(s2.isEmpty()){
15    while(!s1.isEmpty()){
16       s2.push(s1.pop());
17      }  }
18      return s2.pop();
19      }
20    
21    public int peek() {
22        if(s2.isEmpty()){
23    while(!s1.isEmpty()){
24     s2.push(s1.pop());
25        }}
26        return s2.peek();
27            }
28    
29    public boolean empty() {
30        return s1.isEmpty()&& s2.isEmpty();
31    }
32}
33
34/**
35 * Your MyQueue object will be instantiated and called as such:
36 * MyQueue obj = new MyQueue();
37 * obj.push(x);
38 * int param_2 = obj.pop();
39 * int param_3 = obj.peek();
40 * boolean param_4 = obj.empty();
41 */