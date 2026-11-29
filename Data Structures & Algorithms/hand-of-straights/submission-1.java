class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length%groupSize !=0 ) return false;
        List<Integer> res = new ArrayList<>();

        Map<Integer, Integer> hmap = new HashMap<>();
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int card : hand){
            hmap.put(card, hmap.getOrDefault(card,0)+1);
        }
        for(int card : hmap.keySet()){
            minHeap.offer(card);
        }

        while(minHeap != null && !minHeap.isEmpty()){
            int start = minHeap.peek();
            int startCount = hmap.getOrDefault(start,0);

            if(startCount == 0){
                minHeap.poll();
                continue;
            }

            for(int i=0; i < groupSize; i++){
                int card = start+i;
                int count = hmap.getOrDefault(card,0);
                if(count ==0){
                    return false;
                }
                hmap.put(card,count-1);
            }
        }
        return true;
    }
}
