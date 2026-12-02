# ============================================================================
# 505. 迷宫 II - 方法一：BFS 最短路松弛
#
# 【算法思路】
# 球只能停在撞墙前的位置，因此图中的边代表一次连续滚动，权重为该次滚动经过的空地步数。
# 维护 dist[i][j] 记录从起点到达停靠点 (i, j) 的最短距离（初值设为无穷大，dist[si][sj] = 0）。BFS 出队后向四个方向一直滚到撞墙，记录滚动步数 k，若 k < dist[x][y] 则松弛更新并将 (x, y) 入队。
#
# 【图示推演】
# 以起点 (0, 4) 出发：
# dist[0][4] = 0，入队 [(0,4)]
# 向左滚 1 步停在 (0,3)：k=1 < dist[0][3](inf) -> 更新 dist[0][3]=1 并入队
# 后续若从另一路径以更短累计距离 k' 再次停在某点，仍会松弛更新 dist 并重新入队
#
# 【复杂度分析】
# 时间复杂度 O(mn * max(m, n))，空间复杂度 O(mn)。
# ============================================================================

class Solution:
    def shortestDistance(
        self, maze: list[list[int]], start: list[int], destination: list[int]
    ) -> int:
        m, n = len(maze), len(maze[0])
        dirs = (-1, 0, 1, 0, -1)
        si, sj = start
        di, dj = destination
        q = deque([(si, sj)])
        # 初始化二维最短距离表 dist 为无穷大
        dist = [[inf] * n for _ in range(m)]
        dist[si][sj] = 0
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y, k = i, j, dist[i][j]
                # 向当前方向滚至墙壁前停下并记录总步数 k
                while 0 <= x + a < m and 0 <= y + b < n and maze[x + a][y + b] == 0:
                    x, y, k = x + a, y + b, k + 1
                # 若新距离更优则松弛更新并入队
                if k < dist[x][y]:
                    dist[x][y] = k
                    q.append((x, y))
        return -1 if dist[di][dj] == inf else dist[di][dj]
