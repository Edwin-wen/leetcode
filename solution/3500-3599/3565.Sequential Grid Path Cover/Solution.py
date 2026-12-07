# ============================================================================
# 3565. 顺序网格路径覆盖 - 方法一：状态压缩 + DFS
# 【算法思路】
# 网格规模至多 5 x 5 = 25 格，可用 64 位整数位掩码 st 压缩记录每个格子的访问状态（第 i*n + j 位为 1 表示已访问）。
# 路径必须覆盖全部 m * n 个格子且按 1 -> 2 -> ... -> k 顺序访问非零格子，因此合法起点只能是值为 0 或 1 的格子。
# 定义 dfs(i, j, v) 表示当前走到 (i, j)、下一个期望遇到的非零数字为 v：先加入路径并置位 st，若 grid[i][j] == v 则令 v 加 1；向四邻域扩展未访问且值为 0 或 v 的格子；若路径长度达到 m * n 返回 true，否则回溯弹出路径并清除访问位。
# 【图示推演】
# 以 grid = [[0, 0, 0], [0, 1, 2]], k = 2 为例：
# 1. 起点 (0, 0) (值 0, v=1) -> (1, 0) (值 0, v=1) -> (1, 1) (值 1 == v -> v=2)
# 2. 继续扩展 (1, 2) (值 2 == v -> v=3) -> (0, 2) (值 0) -> (0, 1) (值 0)
# 3. 路径长度达到 2 * 3 = 6，直接返回完整路径
# 【复杂度分析】
# 时间复杂度：最坏情况指数级，剪枝后在 m, n <= 5 规模下极快收敛。
# 空间复杂度：O(m * n)，用于存储当前路径与递归调用栈。
# ============================================================================

class Solution:
    def findPath(self, grid: list[list[int]], k: int) -> list[list[int]]:
        def f(i: int, j: int) -> int:
            return i * n + j

        def dfs(i: int, j: int, v: int):
            nonlocal st
            path.append([i, j])
            if len(path) == m * n:
                return True
            # 位掩码标记当前格已访问，若值为 v 则更新期望值 v+1
            st |= 1 << f(i, j)
            if grid[i][j] == v:
                v += 1
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (
                    0 <= x < m
                    and 0 <= y < n
                    # 仅向未访问且值为 0 或 v 的相邻格子递归
                    and (st & 1 << f(x, y)) == 0
                    and grid[x][y] in (0, v)
                ):
                    if dfs(x, y, v):
                        return True
            # 回溯弹出路径并清除位掩码
            path.pop()
            st ^= 1 << f(i, j)
            return False

        m, n = len(grid), len(grid[0])
        st = 0
        path = []
        dirs = (-1, 0, 1, 0, -1)
        for i in range(m):
            for j in range(n):
                # 从所有值为 0 或 1 的起点尝试 DFS
                if grid[i][j] in (0, 1):
                    if dfs(i, j, 1):
                        return path
                    path.clear()
                    st = 0
        return []
