// Last updated: 12/14/2026, 9:16:00 AM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int index=0;
4        for(int i=0;i<nums.length;i++)
5        {
6            nums[index]=nums[i]*nums[i];
7            index++;
8        }
9        Arrays.sort(nums);
10        return nums;
11    }
12}