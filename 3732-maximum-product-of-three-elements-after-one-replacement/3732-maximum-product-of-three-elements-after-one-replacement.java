class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long absVal = num < 0 ? -(long) num : (long) num;
            if (absVal > max1) {
                max2 = max1;
                max1 = absVal;
            } else if (absVal > max2) {
                max2 = absVal;
            }
        }

        return max1 * max2 * 100000L;
    }
}