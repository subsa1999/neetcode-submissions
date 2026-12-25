class Solution {
    void appendAndMerge(List<int[]> list, int[] last) {
        if (list.isEmpty()) {
            list.add(last);
            return;
        }

        if (list.getLast()[1] < last[0]) {
            list.add(last);
            return;
        }

        list.getLast()[0] = Math.min(list.getLast()[0], last[0]);
        list.getLast()[1] = Math.max(list.getLast()[1], last[1]);
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ans = new ArrayList<>();
        boolean inserted = false;

        for (var interval : intervals) {
            if (!inserted && newInterval[0] <= interval[0]) {
                appendAndMerge(ans, newInterval);
                inserted = true;
            }

            appendAndMerge(ans, interval);
        }

        if (!inserted) {
            appendAndMerge(ans, newInterval);
        }

        return ans.toArray(new int[ans.size()][]);
    }
}