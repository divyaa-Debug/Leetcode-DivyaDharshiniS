// Last updated: 09/12/2026, 12:22:07
1class Solution {
2    public int maxScore(String s) {
3        int score=0;
4        int m=0;
5        int n=s.length();
6        for(int i=1;i<n;i++){
7            int z=0;
8            int o=0;
9            for(int j=0;j<i;j++){
10                if(s.charAt(j)=='0')
11                z++;
12            }
13            for(int j=i;j<n;j++){
14                if(s.charAt(j)=='1') o++;
15            }
16            score=z+o;
17            if(score>m)
18            m=score;
19        }
20        return m;
21    }
22}