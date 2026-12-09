// Last updated: 12/9/2026, 11:34:58 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int total=0;
4        for(int i=0;i<nums.length;i++)
5        {
6            total=total+nums[i];
7        }
8        int left=0;
9        for(int i=0;i<nums.length;i++)
10        {
11            int right=total-left-nums[i];
12            if(left==right)
13            {
14                return i;
15            }
16            left=left+nums[i];
17        }
18        return -1;
19
20    }
21}