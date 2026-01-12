package util;

import java.util.List;
import java.util.OptionalLong;

public class MathUtil {

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public static int gcdOfList(List<Integer> nums) {
        if (nums == null || nums.isEmpty()) {
            return 0;
        }
        int g = 0;
        for (int x : nums) {
            g = gcd(g, x);
            if (g == 1) {
                return 1; // tối ưu
            }
        }
        return g;
    }

    /**
     * LCM safe với long. Nếu overflow => return OptionalLong.empty() Quy ước:
     * lcm(0, x) = 0.
     */
    public static OptionalLong lcmOfListSafe(List<Integer> nums) {
        if (nums == null || nums.isEmpty()) {
            return OptionalLong.of(0);
        }

        long l = 1;
        for (int x : nums) {
            l = lcmSafe(l, x);
            if (l < 0) {
                return OptionalLong.empty();
            }
        }
        return OptionalLong.of(l);
    }

    private static long lcmSafe(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (a == 0 || b == 0) {
            return 0;
        }

        long g = gcdLong(a, b);

        // a/g * b có thể overflow
        long div = a / g;

        if (willMultiplyOverflow(div, b)) {
            return -1; // overflow flag
        }
        return div * b;
    }

    private static long gcdLong(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return Math.abs(a);
    }

    private static boolean willMultiplyOverflow(long x, long y) {
        // x, y >= 0
        if (x == 0 || y == 0) {
            return false;
        }
        return x > Long.MAX_VALUE / y;
    }
}
