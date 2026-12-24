// Last updated: 12/24/2026, 2:41:55 PM
1class Solution {
2    public int findPeakElement(int[] nums) {
3        int index=0;
4        for(int i=0;i<nums.length-1;i++)
5        {
6            if(nums[i]>nums[i+1])
7            {
8                 return i;
9            }
10           
11        }
12        return nums.length-1;  
13    }
14}