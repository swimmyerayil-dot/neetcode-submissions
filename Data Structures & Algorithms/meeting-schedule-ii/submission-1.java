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

        Collections.sort(intervals, (a,b)->Integer.compare(a.start,b.start));

        PriorityQueue<Integer>que= new PriorityQueue<>();
        for (Interval intvl:intervals) {
            if (!que.isEmpty() && que.peek()<=intvl.start) {
                que.poll();
            }
            que.offer(intvl.end);
        }
        return que.size();
    }
}
