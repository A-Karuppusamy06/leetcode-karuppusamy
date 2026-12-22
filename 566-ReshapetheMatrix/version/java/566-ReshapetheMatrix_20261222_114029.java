// Last updated: 12/22/2026, 11:40:29 AM
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int m=mat.length;
4        int n=mat[0].length;
5        if(m*n!=r*c)
6        {
7            return mat;
8        }
9        int res[][]=new int[r][c];
10        int k=0;
11        for(int i=0;i<m;i++)
12        {
13            for(int j=0;j<n;j++)
14            {
15                res[k/c][k%c]=mat[i][j];
16                k++;
17            }
18        }
19        return res;
20    }
21}