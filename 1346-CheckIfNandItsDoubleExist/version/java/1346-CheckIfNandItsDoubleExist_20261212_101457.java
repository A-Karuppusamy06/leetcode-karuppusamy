// Last updated: 12/12/2026, 10:14:57 AM
1class Solution {
2    public boolean checkIfExist(int[] arr) {
3        for(int i=0;i<arr.length;i++)
4        {
5            for(int j=0;j<arr.length;j++)
6            {
7                if((i!=j&&arr[i]==2*arr[j]))
8                {
9                    return true;
10                }
11               
12            }
13        }
14        return false;
15    }
16}