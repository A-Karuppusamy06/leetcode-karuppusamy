// Last updated: 12/24/2026, 11:17:52 AM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int max=nums[0];
5        for(int i=0;i<nums.length;i++)
6        {
7            sum+=nums[i];
8            if(sum>max)
9            {
10                max=sum;
11            }
12            if(sum<0)
13            {
14                sum=0;
15            }
16        }
17        return max;
18    }
19}