class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
     
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        int[] dp = new int[1 << n];
        java.util.Arrays.fill(dp, Integer.MIN_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int currentProfit = dp[mask];
            if (currentProfit < 0) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
               if ((mask & (1 << v)) == 0 && (mask & prereqMask[v]) == prereqMask[v]) {
                    int nextMask = mask | (1 << v);
                    int candidate = currentProfit + score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}