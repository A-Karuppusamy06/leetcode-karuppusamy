// Last updated: 12/8/2026, 4:23:01 PM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int sum=0,n,x;
4        n=nums.length;
5        for(int i=0;i<n;i++)
6            sum=sum+nums[i];
7        n=(n*(n+1)/2);
8        return n-sum;
9    }
10}