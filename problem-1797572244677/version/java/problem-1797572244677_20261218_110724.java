// Last updated: 18/12/2026, 11:07:24
1class Solution {
2    public int countPrefixSuffixPairs(String[] words) {
3        int c=0;
4        for(int i=0;i<words.length;i++){
5           for(int j=i+1;j<words.length;j++){
6                if(words[j].startsWith(words[i])&& words[j].endsWith(words[i]))
7                c++;
8            }
9        }
10        return c;
11    }
12}