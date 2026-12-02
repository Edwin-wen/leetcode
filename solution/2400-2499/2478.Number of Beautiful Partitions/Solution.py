# ============================================================================
# 2478. 完美分割的方案数 - 方法一：动态规划 + 前缀和优化
# 【算法思路】
# 若首字符不是质数或末字符是质数，则无法完成完美分割，直接返回 0。
# 设 f[i][j] 表示将前 i 个字符分成 j 段的完美分割方案数，初始 f[0][0] = 1；并维护前缀和 g[i][j] = sum_{t=0..i} f[t][j]。
# 位置 i 可作为某段结尾当且仅当 i >= minLength、s[i-1] 为非质数，且 i == n 或 s[i] 为质数；此时 f[i][j] = g[i - minLength][j - 1]，每步更新前缀和并取模 10^9 + 7。
# 【图示推演】
# 示例: s = 「23542185131」, k = 3, minLength = 2
# 合法切分点 (前非质数、后质数或末尾): i = 4 (「4|2」), i = 7 (「8|5」), i = 9 (「1|3」), i = 11 (末尾)
# i=4:  f[4][1] = g[2][0] = 1
# i=7:  f[7][2] = g[5][1] = 1
# i=9:  f[9][2] = g[7][1] = 1
# i=11: f[11][3] = g[9][2] = f[7][2] + f[9][2] + ... = 3 -> 返回 3。
# 【复杂度分析】
# 时间复杂度：O(nk)，其中 n 为字符串长度，k 为分割段数，借助前缀和将每次转移优化至 O(1)。
# 空间复杂度：O(nk)，二维 DP 数组与前缀和数组共占用 O(nk) 空间。
# ============================================================================

class Solution:
    def beautifulPartitions(self, s: str, k: int, minLength: int) -> int:
        primes = '2357'
        # 首字符非质数或尾字符为质数直接返回 0
        if s[0] not in primes or s[-1] in primes:
            return 0
        mod = 10**9 + 7
        n = len(s)
        f = [[0] * (k + 1) for _ in range(n + 1)]
        g = [[0] * (k + 1) for _ in range(n + 1)]
        f[0][0] = g[0][0] = 1
        for i, c in enumerate(s, 1):
            # 满足合法段尾条件时，用前缀和 O(1) 更新 f[i][j]
            if i >= minLength and c not in primes and (i == n or s[i] in primes):
                for j in range(1, k + 1):
                    f[i][j] = g[i - minLength][j - 1]
            for j in range(k + 1):
                # 累加更新前缀和 g[i][j]
                g[i][j] = (g[i - 1][j] + f[i][j]) % mod
        return f[n][k]
