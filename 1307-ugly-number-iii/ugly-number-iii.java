
class Solution {

    private long gcd(long a, long b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    private long lcm(long a, long b, long limit) {

        if (a > limit) {
            return limit + 1;
        }

        long g = gcd(a, b);
        long x = a / g;

        // Prevent multiplication overflow
        if (x > limit / b) {
            return limit + 1;
        }

        return x * b;
    }

    private long count(long x, long a, long b, long c,
                       long ab, long bc, long ac, long abc) {

        return x / a + x / b + x / c
             - x / ab - x / bc - x / ac
             + x / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long limit = 2_000_000_000L;

        long ab = lcm(a, b, limit);
        long bc = lcm(b, c, limit);
        long ac = lcm(a, c, limit);

        long abc = lcm(ab, c, limit);

        long low = 1;
        long high = limit;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long total = count(mid, a, b, c,
                               ab, bc, ac, abc);

            if (total >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}
