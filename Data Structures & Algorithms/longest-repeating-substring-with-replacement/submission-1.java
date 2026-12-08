class Solution {
    public int characterReplacement(String s, int k) 
    {
      HashMap<Character, Integer> freqCount = new HashMap<>();
      int left= 0;
      int right = 0;
      int maxFreq = 0;
      int best = 0;
      while(right < s.length())
      {
        freqCount.put(s.charAt(right), 
            freqCount.getOrDefault(s.charAt(right), 0) + 1);
        maxFreq = Math.max(maxFreq, freqCount.get(s.charAt(right)));
        int windowLen = right - left + 1;
        if (windowLen - maxFreq > k)
        {
          freqCount.put(s.charAt(left), freqCount.get(s.charAt(left)) - 1);
          left++;  
        }
        best = Math.max(best, right - left + 1);
        right++;
      }
      return best;      
    }
}
