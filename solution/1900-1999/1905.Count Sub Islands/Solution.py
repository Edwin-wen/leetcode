# ============================================================================
# 1905. 统计子岛屿 - 方法一：深度优先搜索（DFS）
#
# 【算法思路】
# grid2 中的一座岛屿是子岛屿，当且仅当该连通块中的每一个陆地格子在 grid1 对应位置也都是 1。
# 遍历 grid2，每遇到未访问的陆地格子 (i, j) 就启动一次 DFS：将沿途访问过的 grid2 格子置为 0 防止重复访问，并将整座岛所有格子对应的 grid1[x][y] 按位与（注意不要短路，必须把整座岛完整淹没）。
# 若整座岛的按位与结果为 1，则子岛屿计数加 1。
#
# 【图示推演】
# grid1: [[1,1,0],[0,1,1]]   grid2: [[1,1,0],[1,1,0]]
# 从 (0,0) 启动 DFS 遍历 grid2 的连通块 {(0,0),(0,1),(1,0),(1,1)}:
# 对应 grid1 值分别为 1, 1, 0, 1 -> 按位与 ok = 1 & 1 & 0 & 1 = 0
# 该岛不是子岛屿，且整座岛已在 grid2 中全部置 0
#
# 【复杂度分析】
# - 时间复杂度：O(m * n)，每个格子至多被访问一次。
# - 空间复杂度：O(m * n)，最坏情况下递归调用栈的深度。
# ============================================================================

class Solution:
    def countSubIslands(self, grid1: list[list[int]], grid2: list[list[int]]) -> int:
        def dfs(i: int, j: int) -> int:
            # 记录 grid1[i][j] 并将 grid2[i][j] 置 0 标记已访问
            ok = grid1[i][j]
            grid2[i][j] = 0
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                # 递归遍历整座岛屿，任一格子不在 grid1 中则置 ok = 0
                if 0 <= x < m and 0 <= y < n and grid2[x][y] and not dfs(x, y):
                    ok = 0
            return ok

        m, n = len(grid1), len(grid1[0])
        dirs = (-1, 0, 1, 0, -1)
        return sum(dfs(i, j) for i in range(m) for j in range(n) if grid2[i][j])
