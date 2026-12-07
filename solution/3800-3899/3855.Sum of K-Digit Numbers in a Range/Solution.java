// clang-format off
// ============================================================================
// 3855. 给定范围内 K 位数字之和 - 方法一：数学 + 快速幂
// 【算法思路】
// 每位独立从 [l, r]（共 n = r - l + 1 个数字）中选取，对称性决定了每个数字在任意数位 i 上恰好出现 n^(k-1) 次。
// 因此所有数字之和为：单数字之和 (l + r) * n / 2 乘以 n^(k-1)，再乘以等比数列之和 (10^k - 1) / 9；大指数用快速幂计算，除以 9 用费马小定理求模逆元。
// 【图示推演】
// 以 l = 1, r = 2, k = 2 为例（n = 2）：
//   单数字之和 sum = (1 + 2) * 2 / 2 = 3
//   每数字在每位出现次数 part1 = 2^(2-1) = 2
//   位权之和 (10^2 - 1) / 9 = 99 / 9 = 11
//   总和 = 3 * 2 * 11 = 66（即 11 + 12 + 21 + 22）
// 【复杂度分析】
// 时间复杂度：O(log k)，快速幂耗时；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int sumOfNumbers(int l, int r, int k) {
        final int mod = 1_000_000_007;

        long n = r - l + 1L;

        // ((l + r) * (r - l + 1) // 2) % mod
        // 计算区间 [l, r] 的数字和 (l + r) * n / 2
        long sum = (long) (l + r) * n / 2 % mod;

        // pow(r - l + 1, k - 1, mod)
        // 快速幂求其余 k-1 位的方案数 n^(k-1)
        long part1 = qpow(n % mod, k - 1, mod);

        // (pow(10, k, mod) - 1)
        // 计算 10^k - 1 对 mod 取模的结果
        long part2 = (qpow(10, k, mod) - 1 + mod) % mod;

        // pow(9, mod - 2, mod)  (Fermat inverse of 9)
        // 利用费马小定理求 9 的模逆元
        long inv9 = qpow(9, mod - 2, mod);

        long ans = sum;
        ans = ans * part1 % mod;
        ans = ans * part2 % mod;
        ans = ans * inv9 % mod;

        return (int) ans;
    }

    // 二进制快速幂计算 a^n % mod
    private int qpow(long a, int n, int mod) {
        long ans = 1;
        a %= mod;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return (int) ans;
    }
}
