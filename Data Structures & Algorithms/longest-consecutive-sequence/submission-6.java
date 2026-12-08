class Solution {
    public int longestConsecutive(int[] nums) 
    {
      HashSet<Integer> set = new HashSet<>();
      for (int i = 0; i < nums.length; i++)
      {
        set.add(nums[i]);
      }
      int best = 0;
      for (int num : set)
      {
        int curr = num;
        int start;
        if(!set.contains(curr - 1))
        {
            start = curr;
            while (set.contains(curr))
            {
              best = Math.max(best, curr - start + 1);
              curr++;
            }
        }
      }
      return best;
    }
}
