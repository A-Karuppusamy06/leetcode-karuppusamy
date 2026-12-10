// Last updated: 12/10/2026, 9:57:01 AM
1class Solution {
2    public void reverseString(char[] s) {
3        int st=0;
4        int end=s.length-1;
5        while(st<end)
6        {
7            char temp=s[st];
8            s[st]=s[end];
9            s[end]=temp;
10            st++;
11            end--;
12        }
13    }
14}