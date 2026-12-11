// Last updated: 11/12/2026, 11:50:03
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase().replaceAll("[^A-Za-z0-9]","");
4        String s1=s;
5        int l=0;
6        int r=s.length()-1;
7        while(l<r){
8             if(s.charAt(l)!=s.charAt(r)) return false;
9            l++;
10            r--;
11        }
12       return true;
13
14    }
15}