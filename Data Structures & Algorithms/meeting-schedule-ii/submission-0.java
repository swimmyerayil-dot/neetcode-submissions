/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        int[] start = new int[intervals.size()];
        int[] end = new int[intervals.size()];

        int i=0;
        for (Interval intr: intervals) {
            start[i]= intr.start;
            end[i] = intr.end;
            i++;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        
        int rooms =0;
        int endPtr=0;
        for (int j=0;j<start.length;j++) {
            if (start[j]<end[endPtr]) {
                rooms++;
            }
            else{
                endPtr++;
            }
        }
        return rooms;

    }
}
