// Last updated: 11/12/2026, 10:49:30
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String w[]=sentence.split(" ");
4        for(int i=0;i<w.length;i++){
5            if(w[i].startsWith(searchWord))
6            return i+1;
7        }
8        return -1;
9    }
10}