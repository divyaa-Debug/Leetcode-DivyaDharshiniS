// Last updated: 22/12/2026, 12:24:53
1class Solution {
2    public boolean backspaceCompare(String s, String t) {
3        Stack<String> st=new Stack<>();
4        Stack<String> st2=new Stack<>();
5        for (int i = 0; i < s.length(); i++) {
6            String ch = String.valueOf(s.charAt(i));
7         
8            if(ch.equals("#")){
9            if (!st.isEmpty())
10            st.pop();
11            }
12            else
13            st.push(ch);
14        }
15         for (int i = 0; i < t.length(); i++) {
16            String ch = String.valueOf(t.charAt(i));
17            if(ch.equals("#")){
18            if (!st2.isEmpty())
19            st2.pop();
20            }
21            else
22            st2.push(ch);
23        }
24        return st.equals(st2);
25    }
26}