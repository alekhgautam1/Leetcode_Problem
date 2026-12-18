class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNum = new long[n];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i] = (i == 0 ? 0 : prefNum[i - 1]) + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1]; // dp[i] = min cost to divide suffix [i..n-1]

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long suffixCost = totalCost - prefCost[i];

            for (int r = i; r < n; r++) {
                long segCost = prefCost[r + 1] - prefCost[i];
                long current = prefNum[r] * segCost + k * suffixCost + dp[r + 1];
                if (current < best) {
                    best = current;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}