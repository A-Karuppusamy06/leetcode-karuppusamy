// Last updated: 12/22/2026, 11:53:18 AM
1class Solution {
2    public boolean isToeplitzMatrix(int[][] matrix) {
3        int m=matrix.length;
4        int n=matrix[0].length;
5        for(int i=0;i<m-1;i++)
6        {
7            for(int j=0;j<n-1;j++)
8            {
9                if(matrix[i][j]!=matrix[i+1][j+1])
10                {
11                    return false;
12                }
13            }
14        }
15        return true;
16    }
17}