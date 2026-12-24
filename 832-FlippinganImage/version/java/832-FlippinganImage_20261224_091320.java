// Last updated: 12/24/2026, 9:13:20 AM
1class Solution {
2    public int[][] flipAndInvertImage(int[][] image) {
3    for(int row[]:image)
4    {
5        int left=0;
6        int right=row.length-1;
7        while(left<=right)
8        {
9            int temp=row[left];
10            row[left]=1-row[right];
11            row[right]=1-temp;
12            left++;
13            right--;           
14        }
15    }
16    return image;
17    }
18}