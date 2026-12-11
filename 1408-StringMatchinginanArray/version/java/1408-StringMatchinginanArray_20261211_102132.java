// Last updated: 11/12/2026, 10:21:32
1class Solution {
2    public List<String> stringMatching(String[] words) {
3        List<String> List=new ArrayList<>();
4        for(int i=0;i<words.length;i++){
5            for(int j=0;j<words.length;j++){
6            if(i!=j && words[j].contains(words[i])){
7             List.add(words[i]);
8             break;
9            }
10            }
11        }
12        return List;
13    }
14}