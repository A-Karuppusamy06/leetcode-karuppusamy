// Last updated: 12/9/2026, 11:11:58 AM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int n;
4        n=nums.length;
5        for(int i=1;i<n;i++)
6        {
7            nums[i]=nums[i]+nums[i-1];
8        }
9        return nums;
10        
11        
12        
13    }
14}