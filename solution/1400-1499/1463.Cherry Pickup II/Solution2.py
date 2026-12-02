# ============================================================================
# 1463. 摘樱桃 II - 方法二：动态规划（空间优化）
# 【算法思路】
# 第 i 行的状态 f[i][j1][j2] 仅依赖第 i - 1 行的状态，因此无需保存整个三维 DP 表。
# 使用两张 n x n 的二维表 f（上一行）和 g（当前行）交替滚动更新，每行计算完毕后交换 f 与 g，将空间复杂度降至 O(n^2)。
# 【图示推演】
# 初始: f[0][n-1] = grid[0][0] + grid[0][n-1], 其余为 -1
# 第 i 行: 由 f[y1][y2] 转移计算 g[j1][j2]
# 行末: swap(f, g)，原当前行成为下一轮的上一行
# 最终答案: 遍历 f 中所有位置的最大值
# 【复杂度分析】
# 时间复杂度：O(m * n^2)，空间复杂度：O(n^2)，其中 m、n 为网格行数和列数。
# ============================================================================

class Solution:
    def cherryPickup(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        f = [[-1] * n for _ in range(n)]
        g = [[-1] * n for _ in range(n)]
        f[0][n - 1] = grid[0][0] + grid[0][n - 1]
        for i in range(1, m):
            for j1 in range(n):
                for j2 in range(n):
                    # 同格只计一次樱桃，避免重复统计
                    x = grid[i][j1] + (0 if j1 == j2 else grid[i][j2])
                    for y1 in range(j1 - 1, j1 + 2):
                        for y2 in range(j2 - 1, j2 + 2):
                            if 0 <= y1 < n and 0 <= y2 < n and f[y1][y2] != -1:
                                # 由上一行状态 f 转移更新当前行 g
                                g[j1][j2] = max(g[j1][j2], f[y1][y2] + x)
            # 交换滚动数组进入下一行
            f, g = g, f
        return max(f[j1][j2] for j1, j2 in product(range(n), range(n)))
