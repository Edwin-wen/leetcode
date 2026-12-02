# ============================================================================
# 1810. 隐藏网格下的最小消耗路径 - 方法一：DFS 建图 + 堆优化 Dijkstra
#
# 【算法思路】
# 网格大小不超过 100 x 100，可将起点固定在 200 x 200 画布的中心 (100, 100)，保证探索不会越界。
# 第一步：使用 DFS 结合 master.canMove 和 master.move 遍历所有可达格子，记录每个格子的进入代价 g[x][y] 以及终点坐标，
# 每次递归返回前沿反方向 (k + 2) % 4 移回原位，恢复机器人现场。
# 第二步：若终点可达，则在已知非负权网格图上运行小根堆优化的 Dijkstra 算法，求起点到终点的最小消耗路径。
#
# 【图示推演】
# 起点 (100, 100), g[100][100] = 0
# DFS 探索: 尝试 U/R/D/L -> move 进入记录 g[nx][ny] -> 递归 -> 反向 move 回溯
# 建图完成后运行 Dijkstra:
#   pq 弹出当前最小代价 (w, x, y) -> 到达 target 直接返回 w
#   否则松弛四邻域并入堆。
#
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，DFS 建图 O(mn)，堆优化 Dijkstra 为 O(mn log(mn))。
# 空间复杂度：O(mn)，存储网格代价数组、距离数组及优先队列。
# ============================================================================

# """
# This is GridMaster's API interface.
# You should not implement it, or speculate about its implementation
# """
# class GridMaster(object):
#    def canMove(self, direction: str) -> bool:
#
#
#    def move(self, direction: str) -> int:
#
#
#    def isTarget(self) -> bool:
#
#


class Solution(object):
    def findShortestPath(self, master: "GridMaster") -> int:
        def dfs(x: int, y: int) -> None:
            nonlocal target
            if master.isTarget():
                target = (x, y)
            for k in range(4):
                dx, dy = dirs[k], dirs[k + 1]
                nx, ny = x + dx, y + dy
                if (
                    0 <= nx < m
                    and 0 <= ny < n
                    and g[nx][ny] == -1
                    and master.canMove(s[k])
                ):
                    # 向方向 k 移动记录消耗，递归后沿反方向回溯恢复位置
                    g[nx][ny] = master.move(s[k])
                    dfs(nx, ny)
                    master.move(s[(k + 2) % 4])

        dirs = (-1, 0, 1, 0, -1)
        s = "URDL"
        m = n = 200
        g = [[-1] * n for _ in range(m)]
        target = (-1, -1)
        sx = sy = 100
        dfs(sx, sy)
        if target == (-1, -1):
            return -1
        pq = [(0, sx, sy)]
        dist = [[inf] * n for _ in range(m)]
        dist[sx][sy] = 0
        while pq:
            w, x, y = heappop(pq)
            # 小根堆首次弹出终点即为最小消耗路径
            if (x, y) == target:
                return w
            for dx, dy in pairwise(dirs):
                nx, ny = x + dx, y + dy
                if (
                    0 <= nx < m
                    and 0 <= ny < n
                    and g[nx][ny] != -1
                    and w + g[nx][ny] < dist[nx][ny]
                ):
                    # 松弛四邻域最短距离并将更优状态入堆
                    dist[nx][ny] = w + g[nx][ny]
                    heappush(pq, (dist[nx][ny], nx, ny))
        return -1
