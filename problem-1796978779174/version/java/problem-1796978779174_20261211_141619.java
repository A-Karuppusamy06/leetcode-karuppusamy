// Last updated: 12/11/2026, 2:16:19 PM
1class Solution {
2    public int countPrefixSuffixPairs(String[] words) {
3        int c=0;
4        for(int i=0;i<words.length;i++)
5        {
6            for(int j=i+1;j<words.length;j++)
7            {
8                if(words[j].startsWith(words[i])&&words[j].endsWith(words[i]))
9                {
10                    c++;
11                  
12                }
13
14            }
15        }
16        return c;
17    }
18}