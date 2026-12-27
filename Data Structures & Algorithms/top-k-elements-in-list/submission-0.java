class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> currMap = new HashMap<>();
        for(int i : nums){
            currMap.put(i, currMap.getOrDefault(i, 0) + 1);
        }
        PriorityQueue<Integer> resultQ = 
        new PriorityQueue<>((a, b) -> currMap.get(a) - currMap.get(b));

        for(int key : currMap.keySet()){
            resultQ.add(key);
            if(resultQ.size() > k){
                resultQ.poll();
            }
        }

        int[] resultArray = new int[k];
        for(int i =0; i<k; i++){
            resultArray[i] = resultQ.poll();
        }
        return resultArray;
    }
}
