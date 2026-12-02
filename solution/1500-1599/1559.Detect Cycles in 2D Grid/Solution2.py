# ============================================================================
# 1559. 二维网格图中探测环 - 方法二：DFS
# 【算法思路】
# 1. 遍历网格中每个未访问格子，对其同字符连通块执行深度优先搜索（DFS）。
# 2. 递归参数携带当前坐标 (x, y) 与父节点坐标 (px, py)，跳过字符不同或等于父节点的邻居。
# 3. 若合法邻居已被访问过，或从该邻居继续递归返回 true，则说明存在环。
# 【图示推演】
# 以 2x2 同字符块 a-a ╱ a-a 为例：
#   dfs(0,0,-1,-1) -> 标记 (0,0) -> 进入 dfs(0,1,0,0)
#   dfs(0,1,0,0)   -> 标记 (0,1) -> 进入 dfs(1,1,0,1)
#   dfs(1,1,0,1)   -> 标记 (1,1) -> 进入 dfs(1,0,1,1)
#   dfs(1,0,1,1)   -> 邻居 (0,0) 非父节点且 vis[0][0]=true -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
# ============================================================================

class Solution:
    def containsCycle(self, grid: list[list[str]]) -> bool:
        def dfs(x: int, y: int, px: int, py: int) -> bool:
            # 标记当前位置已访问
            vis[x][y] = True
            for dx, dy in pairwise(dirs):
                nx, ny = x + dx, y + dy
                if 0 <= nx < m and 0 <= ny < n:
                    # 跳过字符不同或返回父节点的邻居
                    if grid[nx][ny] != grid[x][y] or (nx == px and ny == py):
                        continue
                    # 若邻居已访问或深搜发现环则返回 True
                    if vis[nx][ny] or dfs(nx, ny, x, y):
                        return True
            return False

        m, n = len(grid), len(grid[0])
        vis = [[False] * n for _ in range(m)]
        dirs = (-1, 0, 1, 0, -1)
        for i in range(m):
            for j in range(n):
                if vis[i][j]:
                    continue
                if dfs(i, j, -1, -1):
                    return True
        return False
