// Last updated: 07/12/2026, 20:54:52
1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3        List<List<Integer>> result=new ArrayList<>();
4        s(nums,0,new ArrayList<>(),result);
5        return result;
6    }
7    public void s(int n[],int start,List<Integer> current,List<List<Integer>> result){
8
9        result.add( new ArrayList<>(current));
10        for(int i=start;i<n.length;i++){
11            current.add(n[i]);
12            s(n,i+1,current,result);
13            current.remove(current.size()-1);
14        }
15    }
16}