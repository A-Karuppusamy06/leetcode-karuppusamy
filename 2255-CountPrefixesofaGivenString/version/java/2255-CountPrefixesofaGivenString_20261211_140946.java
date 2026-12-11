// Last updated: 12/11/2026, 2:09:46 PM
1class Solution {
2    public int countPrefixes(String[] words, String s) {
3        int c=0;
4        for(int i=0;i<words.length;i++)
5        {
6            if(s.startsWith(words[i]))
7            {
8                c++;
9            }
10        }
11        return c;
12    }
13}