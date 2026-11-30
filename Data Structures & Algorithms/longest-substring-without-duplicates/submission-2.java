class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLength =0;
        int [] seen = new int[128];
        Arrays.fill(seen,-1);
        for (int right =0;right <s.length();right++) {
            int currentChar = s.charAt(right);
            if (seen[currentChar] >=left) {
                left = seen[currentChar]+1;
            }
            seen[currentChar] = right;
            maxLength =Math.max(maxLength, right-left+1);
        }

        return maxLength;
    }
}
