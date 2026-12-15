// Last updated: 12/15/2026, 9:43:53 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum=0;
4        for(int i=0;i<k;i++)
5        {
6            sum=sum+nums[i];
7        }
8        int max=sum;
9        for(int i=k;i<nums.length;i++)
10        {
11            sum=sum+nums[i]-nums[i-k];
12            if(sum>max)
13            {
14                max=sum;
15            }
16        }
17        return (double) max/k;
18    }
19}