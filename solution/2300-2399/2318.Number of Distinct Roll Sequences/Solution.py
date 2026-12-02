# ============================================================================
# 2318. 不同骰子序列的数目 - 方法一：三维动态规划
# 【算法思路】
# 特判 n == 1 返回 6。对于 n >= 2，定义 dp[k][i][j] 表示长度为 k 且最后两位点数分别为 i+1 与 j+1 的合法骰子序列数。
# 初始化长度为 2 的状态：当 i != j 且 gcd(i+1, j+1) == 1 时，dp[2][i][j] = 1。
# 状态转移：对于长度 k >= 3，枚举合法末两位 (i, j) 及前一位 h，若 gcd(h+1, i+1) == 1 且 h != i 且 h != j，则累加 dp[k-1][h][i] 至 dp[k][i][j] 并取模。
# 【图示推演】
# n = 2: 枚举 (i+1, j+1) ∈ [1..6]x[1..6] 满足 i!=j 且 gcd=1，共 22 对 -> dp[2] 总和 = 22
# n = 3: 对每个合法 (i,j)，枚举前驱 h 满足 h!=i, h!=j 且 gcd(h+1, i+1)=1
#        如 (i=1,j=2)即(2,3) 可接在 h=0(1) 或 h=4(5) 之后: (1,2,3), (5,2,3)
# 最终累加所有 dp[n][i][j] 对 10^9+7 取模
# 【复杂度分析】
# 时间复杂度：O(n * 6^3) = O(n)，每次长度转移最多检查 216 组三元组 (i, j, h)。
# 空间复杂度：O(n * 6^2) = O(n)，三维 DP 表存储各长度下 36 种末两位状态。
# ============================================================================

class Solution:
    def distinctSequences(self, n: int) -> int:
        if n == 1:
            return 6
        mod = 10**9 + 7
        dp = [[[0] * 6 for _ in range(6)] for _ in range(n + 1)]
        for i in range(6):
            for j in range(6):
                # 初始化长度为 2 的合法状态：相邻不相等且互素
                if gcd(i + 1, j + 1) == 1 and i != j:
                    dp[2][i][j] = 1
        for k in range(3, n + 1):
            for i in range(6):
                for j in range(6):
                    if gcd(i + 1, j + 1) == 1 and i != j:
                        for h in range(6):
                            # 前驱 h 需满足与 i 互素，且与 i、j 均不同
                            if gcd(h + 1, i + 1) == 1 and h != i and h != j:
                                # 累加前驱状态 dp[k-1][h][i]
                                dp[k][i][j] += dp[k - 1][h][i]
        ans = 0
        for i in range(6):
            for j in range(6):
                ans += dp[-1][i][j]
        return ans % mod
