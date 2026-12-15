class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[0]-a[0]);

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        for(int key : map.keySet()){
            maxHeap.add(new int[]{map.get(key), key});
        }

        int[] result = new int[k];

        for(int j=0; j<k; j++){
            result[j] = maxHeap.poll()[1];
        }

        return result;
    }
}