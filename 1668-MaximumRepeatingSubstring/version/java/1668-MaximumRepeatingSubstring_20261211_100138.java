// Last updated: 12/11/2026, 10:01:38 AM
1class Solution {
2    public int maxRepeating(String sequence, String word) {
3        int c=0;
4        String temp=word;
5        while(sequence.contains(temp))
6        {
7            c++;
8            temp=temp+word;
9        }
10        return c;
11        
12    }
13}