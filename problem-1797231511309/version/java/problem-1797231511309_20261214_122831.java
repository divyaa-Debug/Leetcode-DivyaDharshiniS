// Last updated: 14/12/2026, 12:28:31
1class Solution {
2    public boolean isHappy(int n) {
3         HashSet<Integer> set=new HashSet<>();
4        
5        while(n!=1&&!set.contains(n)){
6            set.add(n);
7            int sum=0;
8            while(n>0){
9             int d=n%10;
10             sum+=d*d;
11             n/=10;
12            }
13            n=sum;
14        }
15        return n==1;
16    }
17}