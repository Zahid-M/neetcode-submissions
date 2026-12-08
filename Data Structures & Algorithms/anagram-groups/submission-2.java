class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      HashMap<String, List<String>> map = new HashMap<>();
      for (String str: strs)
      {
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        String sortedString = new String(chars);
        if(map.containsKey(sortedString))
        {
            map.get(sortedString).add(str);
        }
        else
        {
            List<String> anagramList = new ArrayList<>();
            anagramList.add(str);
            map.put(sortedString, anagramList);   
        }
      }
      return new ArrayList<>(map.values());
    }
}
