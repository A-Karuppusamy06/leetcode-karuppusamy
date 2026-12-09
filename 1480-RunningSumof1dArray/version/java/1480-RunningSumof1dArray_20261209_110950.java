// Last updated: 12/9/2026, 11:09:50 AM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int i,n;
4        n=nums.length;
5        for(i=1;i<n;i++)
6            nums[i]=nums[i]+nums[i-1];
7        return nums;
8
9        
10        
11    }
12}