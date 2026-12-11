// Last updated: 12/11/2026, 2:38:59 PM
1class Solution {
2    public List<String> findRepeatedDnaSequences(String s) {
3        Set<String> seen=new HashSet<>();
4       Set<String> repeated=new HashSet<>();
5        for(int i=0;i<=s.length()-10;i++)
6        {
7            String word=s.substring(i,i+10);
8            if(seen.contains(word))
9            {
10                repeated.add(word);
11            }
12            else
13            {
14                seen.add(word);
15            }
16        }
17        return new ArrayList<>(repeated);
18    }
19}