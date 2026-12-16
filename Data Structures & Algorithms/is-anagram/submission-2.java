class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> firstMap = new HashMap<>();
        for(char c : s.toCharArray()){
            firstMap.put(c, firstMap.getOrDefault(c, 0) + 1);
        }

        HashMap<Character, Integer> secondMap = new HashMap<>();
        for(char c : t.toCharArray()){
            secondMap.put(c, secondMap.getOrDefault(c, 0) + 1);
        }

        return firstMap.equals(secondMap);

    }


}
