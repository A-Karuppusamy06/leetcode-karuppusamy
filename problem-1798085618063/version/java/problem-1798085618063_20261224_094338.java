// Last updated: 12/24/2026, 9:43:38 AM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3       int total=0;
4       int left=0;
5       for(int i=0;i<nums.length;i++)
6       {
7        total+=nums[i];
8       } 
9       for(int i=0;i<nums.length;i++)
10       {
11        int right=total-left-nums[i];
12        if(right==left)
13        {
14            return i;
15            
16        }
17        left+=nums[i];
18       }
19       return -1;
20    }
21}