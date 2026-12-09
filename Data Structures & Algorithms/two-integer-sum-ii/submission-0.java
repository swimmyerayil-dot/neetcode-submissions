class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<>();

        for (int i=0;i<nums.length; i++) {
            int toSee = target - nums[i];
            if (seen.containsKey(toSee)) {
                return new int[]{seen.get(toSee) +1 , i+1};
            }
            seen.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}
