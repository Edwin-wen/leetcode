# ============================================================================
# 879. 盈利计划 - 方法二：三维动态规划
#
# 【算法思路】
# 定义 f[i][j][k] 表示从前 i 个工作中选择、使用不超过 j 名员工、且至少产生 k 利润的方案数。
# 初始化：不选任何工作时，对任意人数上限 j（0 <= j <= n），至少产生 0 利润的方案数均为 1，即 f[0][j][0] = 1。
# 状态转移：不选第 i 个工作时继承 f[i-1][j][k]；若 j >= group[i-1]，则选第 i 个工作时前 i-1 个工作只需至少产生 max(0, k - profit[i-1]) 的利润，累加 f[i-1][j - group[i-1]][max(0, k - profit[i-1])] 并取模。
#
# 【图示推演】
# 示例：n = 5, minProfit = 3, group = [2, 2], profit = [2, 3]
# 初始 i=0: f[0][0..5][0] = 1（其余为 0）
# i=1 (g=2, p=2): j>=2 时 f[1][j][1..2] += f[0][j-2][0] = 1
# i=2 (g=2, p=3): j=5, k=3 -> f[2][5][3] = f[1][5][3](0) + f[1][3][0](2) = 2
# 最终返回 f[2][5][3] = 2
#
# 【复杂度分析】
# - 时间复杂度：O(m * n * minProfit)，三重循环遍历所有状态。
# - 空间复杂度：O(m * n * minProfit)，三维 DP 数组占用空间。
# ============================================================================

class Solution:
    def profitableSchemes(
        self, n: int, minProfit: int, group: list[int], profit: list[int]
    ) -> int:
        mod = 10**9 + 7
        m = len(group)
        f = [[[0] * (minProfit + 1) for _ in range(n + 1)] for _ in range(m + 1)]
        for j in range(n + 1):
            # 初始化：前 0 个工作达成至少 0 利润的空方案数为 1
            f[0][j][0] = 1
        for i, (x, p) in enumerate(zip(group, profit), 1):
            for j in range(n + 1):
                for k in range(minProfit + 1):
                    # 不选当前工作，继承上一层方案数
                    f[i][j][k] = f[i - 1][j][k]
                    if j >= x:
                        # 人数足够时累加选当前工作的方案数，利润下界截断为 0
                        f[i][j][k] = (f[i][j][k] + f[i - 1][j - x][max(0, k - p)]) % mod
        return f[m][n][minProfit]
