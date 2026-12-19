class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mapFreq= new HashMap<>();
        for (int i=0;i<nums.length;i++){
            mapFreq.merge(nums[i],1,Integer::sum);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b)->Integer.compare(mapFreq.get(a),mapFreq.get(b)));

        for (int key:mapFreq.keySet()){
            minHeap.offer(key);
            if (minHeap.size()>k){
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        int i=0;
        while(!minHeap.isEmpty()){
            result[i]=minHeap.poll();
            i++;
        }
        return result;
    }
}
