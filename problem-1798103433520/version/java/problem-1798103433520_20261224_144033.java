// Last updated: 12/24/2026, 2:40:33 PM
1class Solution {
2    public int findPeakElement(int[] nums) {
3        int index=0;
4        int max=0;
5        for(int i=0;i<nums.length-1;i++)
6        {
7            if(nums[i]>nums[i+1])
8            {
9                 return i;
10            }
11           
12        }
13        return nums.length-1;  
14    }
15}