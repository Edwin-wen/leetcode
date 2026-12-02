# ============================================================================
# 499. 迷宫 III - 方法一：广度优先搜索（最短距离 + 最小字典序路径）
#
# 【算法思路】
# 与迷宫问题不同，本题球滚动途中若经过洞口 (rh, ch) 会立即掉入停止，且需要同时最小化滚动步数并在步数相同时最小化方向串字典序。
# 使用 BFS（松弛更新）维护到达各停靠格的最短步数 dist[x][y] 与最优方向串 path[x][y]；当发现更短步数或同距离更小字典序路径时更新状态，且未落入洞口才继续入队扩展。
#
# 【图示推演】
# 从 (i, j) 尝试方向 d：(x, y) 持续沿 (a, b) 滚动直到撞墙或遇洞 (x==rh && y==ch)
# 若新步数 step < dist[x][y] 或 (step == dist[x][y] && path[i][j]+d < path[x][y])：
#   更新 dist[x][y] = step, path[x][y] = path[i][j] + d
#   仅当 (x, y) != hole 时才入队；结束时若洞口未更新则返回 「impossible」
#
# 【复杂度分析】
# 时间复杂度 O(mn * max(m, n))（最坏松弛次数受状态最短路约束），空间复杂度 O(mn)。
# ============================================================================

class Solution:
    def findShortestWay(
        self, maze: list[list[int]], ball: list[int], hole: list[int]
    ) -> str:
        m, n = len(maze), len(maze[0])
        r, c = ball
        rh, ch = hole
        q = deque([(r, c)])
        dist = [[inf] * n for _ in range(m)]
        dist[r][c] = 0
        path = [[None] * n for _ in range(m)]
        path[r][c] = ''
        while q:
            i, j = q.popleft()
            for a, b, d in [(-1, 0, 'u'), (1, 0, 'd'), (0, -1, 'l'), (0, 1, 'r')]:
                x, y, step = i, j, dist[i][j]
                while (
                    0 <= x + a < m
                    and 0 <= y + b < n
                    and maze[x + a][y + b] == 0
                    # 循环前滚直到撞墙或到达洞口位置 (rh, ch)
                    and (x != rh or y != ch)
                ):
                    x, y = x + a, y + b
                    step += 1
                if dist[x][y] > step or (
                    # 若距离更短或同距字典序更小，则更新 dist 与 path
                    dist[x][y] == step and path[i][j] + d < path[x][y]
                ):
                    dist[x][y] = step
                    path[x][y] = path[i][j] + d
                    # 未落入洞口才入队继续探索
                    if x != rh or y != ch:
                        q.append((x, y))
        return path[rh][ch] or 'impossible'
