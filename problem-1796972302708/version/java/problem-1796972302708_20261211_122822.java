// Last updated: 11/12/2026, 12:28:22
1class Solution {
2    public boolean canConstruct(String r, String m) {
3         int f[]=new int[26];
4         for(int i=0;i<m.length();i++){
5            f[m.charAt(i)-'a']++;
6         }
7         for(int i=0;i<r.length();i++){
8            int d=r.charAt(i)-'a';
9            f[d]--;
10            if(f[d]<0) return false;
11
12         }
13         return true;
14    }
15}