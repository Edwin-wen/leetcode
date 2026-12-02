# ============================================================================
# 1568. 使陆地分离的最少天数 - 方法一：脑筋急转弯
# 【算法思路】
# 1. 任意连通岛屿都存在至少一个角落陆地（相邻陆地不超过 2 块），将其周围至多 2 块陆地变为水即可使岛屿分离，因此答案只可能是 0、1 或 2。
# 2. 先用 DFS 统计当前岛屿数量 count()：若 count() != 1，说明陆地已经分离（0 座或多座岛），直接返回 0。
# 3. 否则枚举每一块陆地临时改为水并重新计数，若出现 count() != 1 则返回 1；若全部尝试后仍为 1 座岛，返回 2。
# 【图示推演】
# 以 grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]] 为例：
#   初始 count() = 1（一座 2x2 岛屿），不能 0 天分离
#   依次尝试挖掉 4 块陆地中的任意 1 块，剩余 3 块仍连通（count() == 1）
#   无法 1 天分离 -> 必然可在 2 天内分离，返回 2
# 【复杂度分析】
# 时间复杂度：O(m^2 * n^2)，空间复杂度：O(mn)，其中 m、n 分别为网格的行数和列数。
# ============================================================================

class Solution:
    def minDays(self, grid: list[list[int]]) -> int:
        # 初始岛屿数量不为 1 时，0 天即已分离
        if self.count(grid) != 1:
            return 0
        m, n = len(grid), len(grid[0])
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    # 枚举将一块陆地变为水，若不再恰为 1 座岛则返回 1
                    grid[i][j] = 0
                    if self.count(grid) != 1:
                        return 1
                    grid[i][j] = 1
        return 2

    def count(self, grid):
        def dfs(i, j):
            grid[i][j] = 2
            for a, b in [[0, -1], [0, 1], [1, 0], [-1, 0]]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                    dfs(x, y)

        m, n = len(grid), len(grid[0])
        cnt = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    dfs(i, j)
                    cnt += 1
        for i in range(m):
            for j in range(n):
                # 还原 DFS 染色标记 2 为 1
                if grid[i][j] == 2:
                    grid[i][j] = 1
        return cnt
