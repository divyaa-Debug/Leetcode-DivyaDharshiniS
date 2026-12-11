// Last updated: 11/12/2026, 12:16:40
1class Solution {
2    public int firstUniqChar(String s) {
3        int f[]=new int[26];
4
5        for(int i=0;i<s.length();i++){
6            f[s.charAt(i)-'a']++;
7        }
8        for(int i=0;i<s.length();i++){
9            if(f[s.charAt(i)-'a']==1)
10            return i;
11        }
12        return -1;
13    }
14}