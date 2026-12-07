// Last updated: 12/7/2026, 11:25:43 AM
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=2)
4        {
5            return n;
6        }
7        int a=1;
8        int b=2;
9        for(int i=3;i<=n;i++)
10        {
11            int c=a+b;
12            a=b;
13            b=c;
14        }
15        return b;
16    }
17}