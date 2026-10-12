// Last updated: 10/12/2026, 8:49:47 PM
1class Solution {
2    public boolean makeEqual(String[] words) {
3        HashMap<Character, Integer> map = new HashMap<>();
4       
5        for(int i = 0; i < words.length; i++){
6            String word = words[i];
7            for(char ch : word.toCharArray()){
8                map.put(ch, map.getOrDefault(ch, 0) + 1);
9            }
10        }
11        for(int count: map.values()){
12            if(count % words.length != 0){
13                return false;
14            }
15        }
16        return true;
17    }
18}