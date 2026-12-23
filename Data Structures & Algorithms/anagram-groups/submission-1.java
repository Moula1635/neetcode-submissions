class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> anagramMap = new HashMap<>();
        for(String s: strs){
            HashMap<Character, Integer> freqMap = buildMap(s);
            anagramMap.putIfAbsent(freqMap, new ArrayList<>());

            anagramMap.get(freqMap).add(s);

        }

        return new ArrayList<>(anagramMap.values());
    }
    public static HashMap<Character, Integer> buildMap(String s){
            HashMap<Character, Integer> presentMap = new HashMap<>();
            for(char c : s.toCharArray()){
                presentMap.put(c, presentMap.getOrDefault(c, 0) + 1);
            }
            return presentMap;
        }
}
