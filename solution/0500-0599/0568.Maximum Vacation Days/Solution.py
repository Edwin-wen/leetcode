# ============================================================================
# 568. 最大休假天数 - 方法一：动态规划
#
# 【算法思路】
# 设 f[k][j] 表示前 k 周结束且第 k 周停留在城市 j 时能够获得的最大休假天数。
# 初始仅城市 0 可达（f[0][0] = 0，其余为 -inf）；每周 j 可由上一周留在 j 或乘航班从满足 flights[i][j]==1 的城市 i 飞入，再累加 days[j][k-1]。
#
# 【图示推演】
#   flights: 0->1, 0->2, 1->0, 1->2, 2->0, 2->1
#   第 0 周: f[0] = [0, -inf, -inf]
#   第 1 周: 可留 0 或飞入 1/2 -> f[1][j] = max(f[0][j], max_{i->j} f[0][i]) + days[j][0]
#   最终取第 K 周所有城市 max(f[K][0..n-1]) 即为全局最大休假天数。
#
# 【复杂度分析】
# 时间复杂度 O(K * n^2)，空间复杂度 O(K * n)，其中 K 为周数，n 为城市数量。
# ============================================================================

class Solution:
    def maxVacationDays(self, flights: list[list[int]], days: list[list[int]]) -> int:
        n = len(flights)
        K = len(days[0])
        # 初始化状态表为 -inf，起点 f[0][0] = 0
        f = [[-inf] * n for _ in range(K + 1)]
        f[0][0] = 0
        for k in range(1, K + 1):
            for j in range(n):
                # 先继承上一周留在城市 j 的最大休假天数
                f[k][j] = f[k - 1][j]
                for i in range(n):
                    # 枚举可乘航班直飞城市 j 的前驱城市 i，并加上本周假期
                    if flights[i][j]:
                        f[k][j] = max(f[k][j], f[k - 1][i])
                f[k][j] += days[j][k - 1]
        return max(f[-1][j] for j in range(n))
