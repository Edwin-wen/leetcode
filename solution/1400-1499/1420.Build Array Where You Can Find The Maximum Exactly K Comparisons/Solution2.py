# ============================================================================
# 1420. 生成数组 - 方法二：前缀和优化
# 【算法思路】
# 在方法一中，刷新最大值的转移项 sum_{j0=1}^{j-1} dp[i-1][c-1][j0] 是关于 j 的前缀和；随着 j 从 1 到 m 递增，只需用变量 prefix 实时累加 dp[c-1][j-1]，即可将内层求和从 O(m) 降为 O(1)。
# 此外，第 i 层状态仅依赖第 i - 1 层，因此使用滚动二维数组 dp 与 nxt 交替更新，将空间复杂度从 O(n * k * m) 降为 O(k * m)。
# 【图示推演】
# 固定长度 i 和代价 c，按 j = 1..m 递推:
#   prefix_j = prefix_{j-1} + dp[c-1][j-1]  (即所有 j0 < j 的方案数之和)
#   nxt[c][j] = (dp[c][j] * j + prefix_j) % mod
# 每完成一层长度 i 后交换 dp 与 nxt，最终累加 dp[k][1..m] 即得答案
# 【复杂度分析】
# 时间复杂度：O(n * k * m)，前缀和优化消除了内层 O(m) 枚举。
# 空间复杂度：O(k * m)，滚动数组仅保留相邻两层状态。
# ============================================================================

class Solution:
    def numOfArrays(self, n: int, m: int, k: int) -> int:
        if k == 0:
            return 0
        mod = 10**9 + 7
        dp = [[0] * (m + 1) for _ in range(k + 1)]
        for j in range(1, m + 1):
            # 长度为 1 时，任意最大值 j 均对应 1 次搜索代价
            dp[1][j] = 1
        for i in range(2, n + 1):
            nxt = [[0] * (m + 1) for _ in range(k + 1)]
            for c in range(1, min(i, k) + 1):
                prefix = 0
                for j in range(1, m + 1):
                    # 增量维护 dp[c-1][1..j-1] 的前缀和
                    prefix = (prefix + dp[c - 1][j - 1]) % mod
                    # 合并最大值不变（乘 j）与刷新最大值（加 prefix）的方案数
                    nxt[c][j] = (dp[c][j] * j + prefix) % mod
            dp = nxt
        return sum(dp[k]) % mod
