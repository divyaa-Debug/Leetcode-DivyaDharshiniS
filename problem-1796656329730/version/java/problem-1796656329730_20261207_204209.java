// Last updated: 07/12/2026, 20:42:09
1class Solution {
2    public List<List<Integer>> permute(int[] nums) {
3        List<List<Integer>> result=new ArrayList<>();
4        bt(nums,new ArrayList<>(),result);
5        return result;
6    }
7    public void bt(int n[],List<Integer> current,List<List<Integer>> result){
8
9        if(current.size()==n.length){
10            result.add(new ArrayList<>(current));
11            return;
12        }
13        for(int i=0;i<n.length;i++){
14            if(current.contains(n[i])){
15            continue;
16            }
17                current.add(n[i]);
18            
19            bt(n,current,result);
20            current.remove(current.size()-1);
21                    }
22    }
23}