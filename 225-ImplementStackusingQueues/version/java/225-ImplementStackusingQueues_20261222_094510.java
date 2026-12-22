// Last updated: 22/12/2026, 09:45:10
1class MyStack {
2Queue<Integer> q;
3    public MyStack() {
4        q=new ArrayDeque<>();
5    }
6    
7    public void push(int x) {
8        q.offer(x);
9        int s=q.size();
10        for(int i=0;i<s-1;i++)
11        q.offer(q.poll());
12    }
13    
14    public int pop() {
15        return q.poll();
16    }
17    
18    public int top() {
19        return q.peek();
20    }
21    
22    public boolean empty() {
23        return q.isEmpty();
24    }
25}
26
27/**
28 * Your MyStack object will be instantiated and called as such:
29 * MyStack obj = new MyStack();
30 * obj.push(x);
31 * int param_2 = obj.pop();
32 * int param_3 = obj.top();
33 * boolean param_4 = obj.empty();
34 */