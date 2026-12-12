// Last updated: 12/12/2026, 9:59:36 AM
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3       HashMap<Integer,Integer> map=new HashMap<>();
4       for(int i:arr)
5       {
6        map.put(i,map.getOrDefault(i,0)+1);
7       } 
8       HashSet<Integer> set=new HashSet<>();
9       
10       for(int count:map.values())
11       {
12        if(set.contains(count))
13        {
14            return false;
15        }
16        else
17        {
18            set.add(count);
19        }
20       }
21       return true;
22    }
23}