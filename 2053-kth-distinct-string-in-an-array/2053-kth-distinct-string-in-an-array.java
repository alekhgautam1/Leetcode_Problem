import java.util.HashSet;
import java.util.Set;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> distinct = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String s : arr) {
            // If we already know it's a duplicate, skip it
            if (duplicates.contains(s)) {
                continue;
            }
            // If it's already in distinct, move it to duplicates
            if (distinct.contains(s)) {
                distinct.remove(s);
                duplicates.add(s);
            } else {
                distinct.add(s);
            }
        }

        // Find the kth distinct string in original order
        for (String s : arr) {
            if (distinct.contains(s) && --k == 0) {
                return s;
            }
        }

        return "";
    }
}