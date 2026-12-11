// Last updated: 12/11/2026, 2:02:29 PM
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String[] words =sentence.split(" ");
4        for(int i=0;i<words.length;i++)
5        {
6            if(words[i].startsWith(searchWord))
7            {
8                return i+1;
9            }
10        }
11        return -1;
12    }
13}