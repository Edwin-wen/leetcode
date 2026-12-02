# ============================================================================
# 1219. 黄金矿工 - 方法一：DFS 回溯
# 【算法思路】
# 1. 网格中最多只有 25 个含金单元格，可枚举每个含金格子作为起点进行深度优先搜索。
# 2. 进入格子 (i, j) 时暂存黄金量 v 并将 grid[i][j] 原地置 0 标记已访问，向四个方向递归取最大收益并加上 v，回溯时恢复 grid[i][j] = v。
# 【图示推演】
# grid = [[0,6,0], [5,8,7], [0,9,0]]
# 从 (2,1)=9 出发 -> 标记 0 -> 递归 (1,1)=8 -> 标记 0 -> 递归 (1,2)=7
# 收益 = 9 + 8 + 7 = 24，回溯依次恢复原值 -> 全局最大 24
# 【复杂度分析】
# 时间复杂度：O(mn + k * 3^k)，k <= 25 为含金格子数；空间复杂度：O(k)（递归栈深度）。
# ============================================================================

class Solution:
    def getMaximumGold(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int) -> int:
            if not (0 <= i < m and 0 <= j < n and grid[i][j]):
                return 0
            v = grid[i][j]
            # 原地置 0 标记已访问，搜索完四方向后恢复现场
            grid[i][j] = 0
            ans = max(dfs(i + a, j + b) for a, b in pairwise(dirs)) + v
            grid[i][j] = v
            return ans

        m, n = len(grid), len(grid[0])
        dirs = (-1, 0, 1, 0, -1)
        # 枚举所有格子作为起点取最大黄金收益
        return max(dfs(i, j) for i in range(m) for j in range(n))
