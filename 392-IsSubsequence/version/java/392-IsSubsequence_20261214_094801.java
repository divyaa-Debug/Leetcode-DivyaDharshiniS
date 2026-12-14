// Last updated: 14/12/2026, 09:48:01
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        if(s.length()>t.length()) return false;
4       int i=0;
5       int j=0;
6
7        while(i<s.length()&&j<t.length()){
8        if(s.charAt(i)==t.charAt(j)){
9            i++;
10            j++;
11        }
12        else
13        j++;
14        }
15        return i==s.length();
16
17    }
18}