class Solution {
    public int[] topKFrequent(int[] nums, int k) {
               HashMap<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
        }
        PriorityQueue<Integer> minHeep = new PriorityQueue<>(
                (a, b) -> freqMap.get(a) - freqMap.get(b)
        );
        for(int num : freqMap.keySet()) {
            minHeep.add(num);
            if(minHeep.size() > k) {
                minHeep.poll();
            }
        }
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeep.poll();
        }return result;
 
    }
}