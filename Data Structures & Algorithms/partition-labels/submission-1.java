class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];

        Arrays.fill(last, -1);

        for (int i = 0; i < s.length(); ++i) {
            int x = s.charAt(i) - 'a';
            last[x] = Math.max(last[x], i);
        }

        int currentStart = 0;
        int currentEnd = 0;
        List<Integer> res = new ArrayList<>();

        for (int i = 0; true; ++i) {
            if (currentEnd < i) {
                res.add(currentEnd - currentStart + 1);
                currentEnd = currentStart = -1;
            }

            if (i == s.length()) {
                break;
            }

            currentEnd = Math.max(currentEnd, last[s.charAt(i) - 'a']);
            if (currentEnd > -1 && currentStart == -1) {
                currentStart = i;
            }
        }

        return res;
    }
}
