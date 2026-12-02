# ============================================================================
# 826. 安排工作以达到最大收益 - 方法二：前缀最大值（动态规划）
# 【算法思路】
# 记最大工作难度为 m = max(difficulty)，开辟长度为 m + 1 的数组 f，初始全为 0。
# 先遍历所有工作，用 f[d] = max(f[d], profit[i]) 记录难度恰好为 d 时的最大收益；再从 1 到 m 做一次前缀最大值递推 f[i] = max(f[i], f[i - 1])，使 f[i] 表示难度不超过 i 的最大收益。
# 最后遍历每个工人 w，直接查表累加 f[min(w, m)]，无需对工人排序。
# 【图示推演】
# 以 difficulty=[2,4,6], profit=[10,20,30], worker=[4,5,7] 为例 (m=6)：
#   填入各难度最大收益: f = [0, 0, 10, 0, 20, 0, 30]
#   前缀最大值递推后:   f = [0, 0, 10, 10, 20, 20, 30]
#   查表累加: f[4]=20 + f[5]=20 + f[min(7,6)]=30 = 70。
# 【复杂度分析】
# 时间复杂度：O(n + m + M)，其中 M = max(difficulty) 为最大难度值。
# 空间复杂度：O(M)，用于存储长度为 M + 1 的前缀最大值数组 f。
# ============================================================================

class Solution:
    def maxProfitAssignment(
        self, difficulty: list[int], profit: list[int], worker: list[int]
    ) -> int:
        m = max(difficulty)
        f = [0] * (m + 1)
        for d, p in zip(difficulty, profit):
            f[d] = max(f[d], p)
        for i in range(1, m + 1):
            # 前缀最大值递推，f[i] 表示难度 <= i 的最大收益
            f[i] = max(f[i], f[i - 1])
        # 直接查表汇总所有工人的最大收益
        return sum(f[min(w, m)] for w in worker)
