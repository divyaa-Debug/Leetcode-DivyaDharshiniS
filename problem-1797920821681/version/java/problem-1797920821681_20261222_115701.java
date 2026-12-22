// Last updated: 22/12/2026, 11:57:01
1class Solution {
2    public int calPoints(String[] op) {
3        Stack<Integer> st=new Stack<>();
4        for(String i: op){
5            if(i.equals("C"))
6            st.pop();
7            else if(i.equals("D"))
8            st.push(2 * st.peek());
9            else if(i.equals("+")){
10        int l=st.pop();
11        int sd=st.peek();
12        st.push(l);
13        st.push(l+sd);
14            }
15            else
16            st.push(Integer.parseInt(i));
17        }
18        int s=0;
19        for(int i:st)
20        s+=i;
21        return s;
22
23    }
24}