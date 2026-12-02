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
        List<Integer> points = new ArrayList<>();
        for (var interval : intervals) {
            points.add(interval.start);
            points.add(-interval.end);
        }

        Collections.sort(points, (x, y) -> {
            if (Math.abs(x) == Math.abs(y)) {
                return Integer.compare(x, y);
            }

            return Integer.compare(Math.abs(x), Math.abs(y));
        });

        int room = 0;
        int max = 0;
        for (int point : points) {
            room += (point >= 0 ? 1 : -1);
            max = Math.max(room, max);
        }
        return max;
    }
}
