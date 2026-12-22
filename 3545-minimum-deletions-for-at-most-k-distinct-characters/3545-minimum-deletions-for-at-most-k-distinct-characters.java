import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        int toRemove = distinct - k;
        if (toRemove <= 0) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int removed = 0;
        for (int count : freq) {
            if (count > 0) {
                deletions += count;
                removed++;
                if (removed == toRemove) {
                    break;
                }
            }
        }

        return deletions;
    }
}