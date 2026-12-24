// Last updated: 12/24/2026, 9:39:11 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        HashMap<Character,Integer>map=new HashMap<>();
4        for(char ch:s.toCharArray())
5        {
6            map.put(ch,map.getOrDefault(ch,0)+1);
7        }
8        int length=0;
9        for(int a:map.values())
10        {
11            length+=(a/2)*2;
12
13        }
14        if(length<s.length())
15        {
16            length++;
17        }
18        return length;
19    }
20}