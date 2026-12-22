// Last updated: 12/22/2026, 1:47:58 PM
1class Solution {
2    public int[][] transpose(int[][] matrix) {
3        int m=matrix.length;
4        int n=matrix[0].length;
5        int[][] ans=new int[n][m];
6        for(int i=0;i<m;i++)
7        {
8            for(int j=0;j<n;j++)
9            {
10                ans[j][i]=matrix[i][j];
11            }
12        }
13        return ans;
14    }
15}