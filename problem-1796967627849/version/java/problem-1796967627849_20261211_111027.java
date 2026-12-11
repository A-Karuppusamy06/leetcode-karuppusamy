// Last updated: 12/11/2026, 11:10:27 AM
1class Solution {
2    public List<String> stringMatching(String[] words) {
3        List<String>list=new ArrayList<>();
4        for(int i=0;i<words.length;i++)
5        {
6            for(int j=0;j<words.length;j++)
7            {
8                if(i!=j&&words[j].contains(words[i]))
9                {
10                    if(!list.contains(words[i]))
11                    {
12                    list.add(words[i]);
13                    break;
14                    }
15                }
16            }
17        }
18        return list;
19    }
20}