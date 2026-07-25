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
         Collections.sort(intervals,(a,b)->a.start-b.start);
         int max=0;
         int current_rooms=0;
         PriorityQueue<Integer> pq=new PriorityQueue<>();
         for(int i=0;i<intervals.size();i++)
         {
            while(pq.size()>0 && pq.peek()<=intervals.get(i).start)
            {pq.poll();
            current_rooms--;}
            current_rooms++;
            max=Math.max(max,current_rooms);
            pq.add(intervals.get(i).end);
         }
          return max;
    }
}
