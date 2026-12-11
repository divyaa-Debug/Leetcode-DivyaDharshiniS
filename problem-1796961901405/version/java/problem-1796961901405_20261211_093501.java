// Last updated: 11/12/2026, 09:35:01
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if(s.length()!=goal.length()) return false;
4        String d=s+s;
5        return d.contains(goal);
6    }
7}