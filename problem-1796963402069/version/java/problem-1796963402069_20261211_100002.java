// Last updated: 11/12/2026, 10:00:02
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if(!(str1+str2).equals(str2+str1)) return "";
4        int a=str1.length();
5        int b=str2.length();
6        while(b!=0){
7            int t=b;
8            b=a%b;
9            a=t;
10            }
11        return str1.substring(0,a);
12    }
13}