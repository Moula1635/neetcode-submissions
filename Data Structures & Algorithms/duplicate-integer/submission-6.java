class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> dupeSet = new HashSet<>();
        for(int n : nums){
            if(!dupeSet.add(n)){
                return true;
            }
        }
        return false;
    }
}