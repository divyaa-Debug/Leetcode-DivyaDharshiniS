// Last updated: 11/12/2026, 11:02:01
1class Solution {
2    public int prefixCount(String[] words, String pref) {
3        int c=0;
4        for(int i=0;i<words.length;i++){
5            if(words[i].startsWith(pref)){
6                c++;
7            }
8        }
9        return c;
10    }
11}