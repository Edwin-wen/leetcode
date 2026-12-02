// clang-format off
// ============================================================================
// 1808. 好因子的最大数目 - 方法一：问题转换 + 快速幂
//
// 【算法思路】
// 设 n 的质因数分解为 a1^k1 * a2^k2 * ... * am^km，则质因子总数 k1 + ... + km <= primeFactors。
// 好因子必须包含每个质因子至少一次，因此好因子个数等于各指数之积 k1 * k2 * ... * km。
// 问题等价于将整数 primeFactors 拆分为若干正整数使其乘积最大：当 primeFactors < 4 时直接返回自身；
// 否则尽量拆分为 3，按 primeFactors % 3 余 0、1、2 分别对应 3^k、4 * 3^(k-1)、2 * 3^k，并用快速幂取模。
//
// 【图示推演】
// 示例: primeFactors = 8
//   8 = 3 + 3 + 2 (余 2)
//   最大乘积 = 3^2 * 2 = 18
// 示例: primeFactors = 7
//   7 = 3 + 4 (余 1，避免拆出 1)
//   最大乘积 = 3^1 * 4 = 12。
//
// 【复杂度分析】
// 时间复杂度：O(log primeFactors)，快速幂的时间复杂度。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxNiceDivisors(int primeFactors) {
        if (primeFactors < 4) {
            // 小于 4 时不拆分乘积最大，直接返回
            return primeFactors;
        }
        const int mod = 1e9 + 7;
        auto qpow = [&](long long a, long long n) {
            long long ans = 1;
            // 二进制快速幂计算 a^n mod (10^9 + 7)
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return (int) ans;
        };
        if (primeFactors % 3 == 0) {
            return qpow(3, primeFactors / 3);
        }
        if (primeFactors % 3 == 1) {
            // 余 1 时少拆一个 3 改为乘以 4，避免拆出 1
            return qpow(3, primeFactors / 3 - 1) * 4L % mod;
        }
        return qpow(3, primeFactors / 3) * 2 % mod;
    }
};