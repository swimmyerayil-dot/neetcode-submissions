class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a,b) ->Integer.compare(a[0],b[0]));
        int[] currentInterval= intervals[0];
        result.add(currentInterval);
        for (int i=1;i< intervals.length;i++) {
            if (currentInterval[1]>=intervals[i][0]) {
                currentInterval[1] = Math.max(currentInterval[1], intervals[i][1]);
            }
            else{
               
                currentInterval=intervals[i];
                 result.add(currentInterval);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
