class Solution {
    public int maxProduct(int[] nums) {
        int currMin=nums[0];
        int currMax=nums[0];
        int maxProd=nums[0];
        for (int i=1;i<nums.length;i++){
            int x=nums[i];
            int prevMax=currMax;
            currMax=Math.max(x,Math.max(x*currMin,x*prevMax));
            currMin=Math.min(x,Math.min(x*currMin,x*prevMax));
            maxProd=Math.max(currMax,maxProd);
        }
        return maxProd;
    }
}
