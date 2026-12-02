// clang-format off
// ============================================================================
// 878. 第 N 个神奇数字 - 方法一：数学（容斥原理）+ 二分查找
//
// 【算法思路】
// 根据容斥原理，在 [1, x] 范围内能被 a 或 b 整除的正整数个数为 f(x) = floor(x / a) + floor(x / b) - floor(x / lcm(a, b))。
// 由于 f(x) 随 x 单调非递减，第 n 个神奇数字等价于满足 f(x) >= n 的最小正整数 x。
// 在区间 [0, (a + b) * n] 上二分查找满足条件的最小 x，最后对 10^9 + 7 取模返回。
//
// 【图示推演】
// 示例：n = 4, a = 2, b = 3 -> c = lcm(2, 3) = 6
// f(x) = x//2 + x//3 - x//6
// x = 2: f(2) = 1 + 0 - 0 = 1
// x = 4: f(4) = 2 + 1 - 0 = 3
// x = 5: f(5) = 2 + 1 - 0 = 3 < 4
// x = 6: f(6) = 3 + 2 - 1 = 4 >= 4 -> 最小满足条件的 x 为 6
//
// 【复杂度分析】
// - 时间复杂度：O(log((a + b) * n))，二分查找的次数为上界的对数级。
// - 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int nthMagicalNumber(int n, int a, int b) {
        // 计算 a 和 b 的最小公倍数 c
        int c = a * b / gcd(a, b);
        long l = 0, r = (long) (a + b) * n;
        while (l < r) {
            long mid = l + r >>> 1;
            // 容斥原理计算 [1, mid] 中神奇数字的总数
            if (mid / a + mid / b - mid / c >= n) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 返回第 n 个神奇数字对 MOD 取模的结果
        return (int) (l % MOD);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}