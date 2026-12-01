class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;

        long lcmAB = lcm(a, b);
        long lcmAC = lcm(a, c);
        long lcmBC = lcm(b, c);
        long lcmABC = lcm(lcmAB, c);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = countUgly(mid, a, b, c, lcmAB, lcmAC, lcmBC, lcmABC);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUgly(long x, long a, long b, long c,
                           long lcmAB, long lcmAC, long lcmBC, long lcmABC) {
        return (x / a) + (x / b) + (x / c)
                - (x / lcmAB) - (x / lcmAC) - (x / lcmBC)
                + (x / lcmABC);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        if (x == 0 || y == 0) {
            return 0;
        }
       
        long g = gcd(x, y);
        long div = x / g;
        if (y > Long.MAX_VALUE / div) {
            return Long.MAX_VALUE;
        }
        return div * y;
    }
}