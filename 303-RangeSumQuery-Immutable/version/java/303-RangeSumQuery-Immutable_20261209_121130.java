// Last updated: 12/9/2026, 12:11:30 PM
1class NumArray {
2int[] prefix;
3    public NumArray(int[] nums) {
4        prefix=new int[nums.length+1];
5        for(int i=0;i<nums.length;i++)
6        {
7            prefix[i+1]=prefix[i]+nums[i];
8        }
9    }
10    
11    public int sumRange(int left, int right) {
12       return prefix[right+1]-prefix[left];
13    }
14}
15
16/**
17 * Your NumArray object will be instantiated and called as such:
18 * NumArray obj = new NumArray(nums);
19 * int param_1 = obj.sumRange(left,right);
20 */