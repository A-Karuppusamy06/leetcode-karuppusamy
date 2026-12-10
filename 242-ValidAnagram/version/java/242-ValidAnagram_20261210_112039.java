// Last updated: 12/10/2026, 11:20:39 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length())
4        {
5            return false;
6        }
7        char[] a=s.toCharArray();
8        char[] b=t.toCharArray();
9        Arrays.sort(a);
10        Arrays.sort(b);
11        return Arrays.equals(a,b);
12    }
13}