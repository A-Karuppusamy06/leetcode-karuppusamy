// Last updated: 12/11/2026, 9:27:33 AM
1class Solution {
2    public boolean validPalindrome(String s) {
3        int left=0;
4        int right=s.length()-1;
5        while(left<right)
6        {
7            if(s.charAt(left)!=s.charAt(right))
8            {
9
10            
11            return isPalindrome(s,left+1,right)||isPalindrome(s,left,right-1);
12        }
13        left++;
14        right--;
15        }
16        return true;
17    }
18    public boolean isPalindrome(String s,int left,int right)
19    {
20       
21        while(left<right)
22        {
23            if(s.charAt(left)!=s.charAt(right))
24            {
25                return false;
26            }
27            left++;
28            right--;
29        }
30        return true;
31    }
32}