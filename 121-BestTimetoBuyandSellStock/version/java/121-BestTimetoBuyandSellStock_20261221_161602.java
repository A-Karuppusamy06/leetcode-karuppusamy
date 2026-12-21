// Last updated: 12/21/2026, 4:16:02 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int min=prices[0];
4        int profit=0;
5        for(int i=1;i<prices.length;i++)
6        {
7            if(prices[i]<min)
8            {
9                min=prices[i];
10            }
11            else if(prices[i]-min>profit)
12            {
13                profit=prices[i]-min;
14                            }
15        }
16        return profit;
17    }
18}