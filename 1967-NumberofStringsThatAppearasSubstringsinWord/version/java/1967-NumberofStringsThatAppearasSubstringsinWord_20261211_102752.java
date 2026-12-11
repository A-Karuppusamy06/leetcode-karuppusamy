// Last updated: 12/11/2026, 10:27:52 AM
1class Solution {
2    public int numOfStrings(String[] patterns, String word) {
3        int c=0;
4        for(int i=0;i<patterns.length;i++)
5        {
6            if(word.contains(patterns[i]))
7            {
8                c++;
9            }
10        }
11        return c;
12    }
13}