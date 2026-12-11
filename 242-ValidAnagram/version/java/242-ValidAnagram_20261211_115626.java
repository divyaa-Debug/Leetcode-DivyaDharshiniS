// Last updated: 11/12/2026, 11:56:26
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        char s1[]=s.toCharArray();
4        char t1[]=t.toCharArray();
5        Arrays.sort(s1);
6        Arrays.sort(t1);
7        if(Arrays.equals(s1,t1)) return true;
8        return false;
9    }
10}