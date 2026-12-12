// Last updated: 12/12/2026, 9:14:48 AM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int index=0;
4        for(int i=0;i<nums.length;i++)
5        {
6            if(nums[i]!=0)
7            {
8                nums[index]=nums[i];
9                index++;
10            }
11            
12        }
13
14        while(index<nums.length)
15            {
16                nums[index]=0;
17                index++;
18            }
19           
20    }
21}