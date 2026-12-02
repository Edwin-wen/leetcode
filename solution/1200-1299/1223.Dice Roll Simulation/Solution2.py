# ============================================================================
# 1223. 掷骰子模拟 - 方法二：动态规划（前缀递推）
# 【算法思路】
# 1. 定义 f[i][j][x] 表示前 i 次投掷结束后，最后一次点数为 j 且已连续出现 x 次的合法序列数；边界 f[1][j][1] = 1 (1 <= j <= 6)。
# 2. 对 i = 2..n 枚举上一状态 (j, x) 与当前点数 k：若 k != j 则累加到 f[i][k][1]；若 k == j 且 x + 1 <= rollMax[j-1] 则累加到 f[i][j][x+1]。最终求和所有 f[n][j][x]。
# 【图示推演】
# i = 1: f[1][1..6][1] = 1
# i = 2: 从 f[1][j][1] 向 k != j 转移得 f[2][k][1] += 1；向 k == j (若 rollMax[j-1] >= 2) 转移得 f[2][j][2] += 1
# 累加 i = n 层所有合法 (j, x) 状态即得总方案数
# 【复杂度分析】
# 时间复杂度：O(n * 6^2 * M)；空间复杂度：O(n * 6 * M)。
# ============================================================================

class Solution:
    def dieSimulator(self, n: int, rollMax: list[int]) -> int:
        f = [[[0] * 16 for _ in range(7)] for _ in range(n + 1)]
        for j in range(1, 7):
            # 初始化第 1 次投掷的边界状态
            f[1][j][1] = 1
        for i in range(2, n + 1):
            for j in range(1, 7):
                for x in range(1, rollMax[j - 1] + 1):
                    for k in range(1, 7):
                        if k != j:
                            # 换面转移：连续次数重置为 1
                            f[i][k][1] += f[i - 1][j][x]
                        elif x + 1 <= rollMax[j - 1]:
                            # 续面转移：在不超过 rollMax 上限时连续次数加 1
                            f[i][j][x + 1] += f[i - 1][j][x]
        mod = 10**9 + 7
        ans = 0
        for j in range(1, 7):
            for x in range(1, rollMax[j - 1] + 1):
                ans = (ans + f[n][j][x]) % mod
        return ans
