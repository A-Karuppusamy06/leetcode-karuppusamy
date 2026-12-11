// Last updated: 12/11/2026, 2:06:39 PM
1class Solution {
2    public int prefixCount(String[] words, String pref) {
3        int c=0;
4        for(int i=0;i<words.length;i++)
5        {
6            if(words[i].startsWith(pref))
7            {
8                c++;
9            }
10        }
11
12        return c;
13    }
14}