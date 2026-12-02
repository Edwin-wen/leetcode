# ============================================================================
# 1808. 好因子的最大数目 - 方法一：问题转换 + 快速幂
#
# 【算法思路】
# 设 n 的质因数分解为 a1^k1 * a2^k2 * ... * am^km，则质因子总数 k1 + ... + km <= primeFactors。
# 好因子必须包含每个质因子至少一次，因此好因子个数等于各指数之积 k1 * k2 * ... * km。
# 问题等价于将整数 primeFactors 拆分为若干正整数使其乘积最大：当 primeFactors < 4 时直接返回自身；
# 否则尽量拆分为 3，按 primeFactors % 3 余 0、1、2 分别对应 3^k、4 * 3^(k-1)、2 * 3^k，并用快速幂取模。
#
# 【图示推演】
# 示例: primeFactors = 8
#   8 = 3 + 3 + 2 (余 2)
#   最大乘积 = 3^2 * 2 = 18
# 示例: primeFactors = 7
#   7 = 3 + 4 (余 1，避免拆出 1)
#   最大乘积 = 3^1 * 4 = 12。
#
# 【复杂度分析】
# 时间复杂度：O(log primeFactors)，快速幂的时间复杂度。
# 空间复杂度：O(1)，仅使用常数额外空间。
# ============================================================================

class Solution:
    def maxNiceDivisors(self, primeFactors: int) -> int:
        mod = 10**9 + 7
        if primeFactors < 4:
            return primeFactors
        if primeFactors % 3 == 0:
            # 3 的倍数全部拆分为 3，使用内置快速幂取模
            return pow(3, primeFactors // 3, mod) % mod
        if primeFactors % 3 == 1:
            # 余 1 时少拆一个 3 改为乘以 4
            return 4 * pow(3, primeFactors // 3 - 1, mod) % mod
        return 2 * pow(3, primeFactors // 3, mod) % mod
