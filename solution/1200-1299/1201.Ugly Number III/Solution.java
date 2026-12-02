// clang-format off
// ============================================================================
// 1201. 丑数 III - 方法一：二分查找 + 容斥原理
// 【算法思路】
// 1. 记 f(x) 为 [1, x] 内能被 a、b 或 c 整除的正整数个数，由容斥原理可得 f(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(b,c) - x/lcm(a,c) + x/lcm(a,b,c)。
// 2. f(x) 随 x 单调不减，第 n 个丑数即为满足 f(x) >= n 的最小正整数 x；在 [1, 2*10^9] 上二分查找即可。
// 【图示推演】
// n = 3, a = 2, b = 3, c = 5 -> lcm: ab=6, bc=15, ac=10, abc=30
// 检验 x = 4: f(4) = 4/2 + 4/3 + 4/5 - 0 - 0 - 0 + 0 = 2 + 1 + 0 = 3 >= 3
// 检验 x = 3: f(3) = 1 + 1 + 0 = 2 < 3 -> 最小满足条件的 x = 4
// 【复杂度分析】
// 时间复杂度：O(log U + log(max(a,b,c)))，U = 2 * 10^9 为二分上界；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // 使用 long 预处理各最小公倍数防止乘法溢出
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        long l = 1, r = 2000000000;
        while (l < r) {
            long mid = (l + r) >> 1;
            // 容斥计算 [1, mid] 内丑数个数，满足 >= n 则收缩右边界
            if (mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ac + mid / abc >= n) {
                r = mid;
            } else {
                // 丑数数量不足，增大左边界
                l = mid + 1;
            }
        }
        return (int) l;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return a * b / gcd(a, b);
    }
}