// Last updated: 09/12/2026, 14:29:55
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        int y=0,m=0;
4        for(int i=1950;i<2050;i++){
5            int c=0;
6            for(int j=0;j<logs.length;j++){
7                if(logs[j][0]<=i && i<logs[j][1])
8                c++;
9            }
10            if(c>m){
11            m=c;
12            y=i;
13            }
14        }
15        return y;
16    }
17}