// Last updated: 12/22/2026, 2:19:33 PM
1class Solution {
2    public int diagonalSum(int[][] mat) {
3        int n=mat.length;
4        int sum=0;
5        for(int i=0;i<n;i++)
6        {
7            sum+=mat[i][i];
8            if(i!=(n-1-i))
9            {
10                sum+=mat[i][n-1-i];
11            }
12        }
13        return sum;
14    }
15}