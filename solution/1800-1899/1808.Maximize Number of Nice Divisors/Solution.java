// clang-format off
// ============================================================================
// 1808. 好因子的最大数目 - 方法一：问题转换 + 快速幂
//
// 【题目描述】
// 给你一个正整数 primeFactors 。你需要构造一个正整数 n ，它满足以下条件：
//
// - n 质因数（质因数需要考虑重复的情况）的数目 不超过 primeFactors 个。
//
// - n 好因子的数目最大化。如果 n 的一个因子可以被 n 的每一个质因数整除，我们称这个因子是 好因子 。比方说，如果 n = 12 ，那么它的质因数为 [2,2,3] ，那么 6 和 12 是好因子，但 3 和 4 不是。
//
// 请你返回 n 的好因子的数目。由于答案可能会很大，请返回答案对 10^9 + 7 取余 的结果。
//
// 请注意，一个质数的定义是大于 1 ，且不能被分解为两个小于该数的自然数相乘。一个数 n 的质因子是将 n 分解为若干个质因子，且它们的乘积为 n 。
//
// 示例 1：
//
// 输入：primeFactors = 5
// 输出：6
// 解释：200 是一个可行的 n 。
// 它有 5 个质因子：[2,2,2,5,5] ，且有 6 个好因子：[10,20,40,50,100,200] 。
// 不存在别的 n 有至多 5 个质因子，且同时有更多的好因子。
//
// 示例 2：
//
// 输入：primeFactors = 8
// 输出：18
//
// 提示：
//
// - 1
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
    private final int mod = (int) 1e9 + 7;

    public int maxNiceDivisors(int primeFactors) {
        if (primeFactors < 4) {
            // 小于 4 时直接返回自身
            return primeFactors;
        }
        if (primeFactors % 3 == 0) {
            return qpow(3, primeFactors / 3);
        }
        if (primeFactors % 3 == 1) {
            // 余 1 时拆成 3^(k-1) * 4 避免出现因子 1
            return (int) (4L * qpow(3, primeFactors / 3 - 1) % mod);
        }
        return 2 * qpow(3, primeFactors / 3) % mod;
    }

    private int qpow(long a, long n) {
        long ans = 1;
        // 二进制快速幂计算 a^n mod (10^9 + 7)
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return (int) ans;
    }
}