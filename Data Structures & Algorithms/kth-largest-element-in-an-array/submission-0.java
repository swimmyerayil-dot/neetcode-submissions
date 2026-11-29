class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> que = new PriorityQueue<>((a,b)->Integer.compare(a,b));
        for (int i=0;i<nums.length;i++){
            que.offer(nums[i]);
            if (que.size() >k) {
                que.poll();
            }
        }
        return que.poll();
    }
}
