// Last updated: 12/8/2026, 12:29:00 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++)
6        {
7            if(nums[i]==1)
8            {
9                c++;
10            
11             if(c>max)
12            {
13                max=c;
14            }}
15            else
16            {
17                c=0;
18            }
19        }
20        return max;
21    }
22}