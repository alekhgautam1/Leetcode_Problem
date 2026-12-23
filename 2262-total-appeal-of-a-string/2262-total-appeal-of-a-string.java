import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long total = 0;
        long cur = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            total += cur;
            last[c] = i;
        }

        return total;
    }
}