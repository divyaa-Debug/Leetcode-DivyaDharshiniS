// Last updated: 11/12/2026, 09:44:00
1class Solution {
2    public int maxRepeating(String s, String w) {
3        int c=0;
4        String t=w;
5        while(s.contains(t)){
6            c++;
7            t+=w;
8        }
9 return c;
10    }
11}