// Last updated: 12/12/2026, 10:28:44 AM
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        int index=0;
4        int sum=0;
5        for(int i=0;i<nums.length;i++)
6        {
7            int c=0;
8            for(int j=0;j<nums.length;j++)
9            {
10                if(nums[i]==nums[j])
11                {
12                    
13                    c++;
14                }
15            }
16            if(c==1)
17            {
18                sum=sum+nums[i];
19            }
20        }
21        return sum;
22    }
23}