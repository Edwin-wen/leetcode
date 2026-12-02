# ============================================================================
# 1559. 二维网格图中探测环 - 方法一：BFS
# 【算法思路】
# 1. 遍历网格中每个未访问的格子作为起点，对其所在的同字符连通块进行广度优先搜索（BFS）。
# 2. 队列中同时记录当前坐标 (x, y) 及其父节点坐标 (px, py)，避免立刻走回上一步的格子形成假环。
# 3. 若当前格子的同字符邻居不是父节点且已被访问过，说明连通块中存在长度 >= 4 的环，直接返回 true。
# 【图示推演】
# 以 2x2 同字符块 a-a ╱ a-a 为例：
#   起点 (0,0) 入队，父 (-1,-1)，vis[0][0]=true
#   扩展出 (0,1) 父 (0,0) 与 (1,0) 父 (0,0)，均标记已访问
#   扩展 (0,1) 得 (1,1) 父 (0,1)，标记已访问
#   扩展 (1,0) 时访问邻居 (1,1)：非父节点且已访问 -> 探测到环，返回 true
# 【复杂度分析】
# 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
# ============================================================================

class Solution:
    def containsCycle(self, grid: list[list[str]]) -> bool:
        m, n = len(grid), len(grid[0])
        vis = [[False] * n for _ in range(m)]
        dirs = (-1, 0, 1, 0, -1)
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if vis[i][j]:
                    continue
                vis[i][j] = True
                # 压入起点及父节点坐标 (-1, -1)
                q = [(i, j, -1, -1)]
                while q:
                    x, y, px, py = q.pop()
                    for dx, dy in pairwise(dirs):
                        nx, ny = x + dx, y + dy
                        if 0 <= nx < m and 0 <= ny < n:
                            # 跳过字符不同或直接返回父节点的邻居
                            if grid[nx][ny] != grid[i][j] or (nx == px and ny == py):
                                continue
                            # 非父节点且已访问，说明存在合法环
                            if vis[nx][ny]:
                                return True
                            vis[nx][ny] = True
                            q.append((nx, ny, x, y))
        return False
