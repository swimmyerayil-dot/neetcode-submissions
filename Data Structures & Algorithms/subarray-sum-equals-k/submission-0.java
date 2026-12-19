class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int sumSoFar=0;
        map.put(0,1);
        int count=0;
        for (int num:nums) {
            sumSoFar = sumSoFar+num;
            int target = sumSoFar-k;
            if (map.containsKey(target)) {
                count+=map.getOrDefault(target,1);
            }
            map.merge(sumSoFar,1,Integer::sum);

        }
        return count;
        
    }
}