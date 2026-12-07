# ============================================================================
# 505. 迷宫 II - 方法一：BFS 最短路松弛
#
# 【题目描述】
# 迷宫中有一个球，它有空地 (表示为 0) 和墙 (表示为 1)。球可以向上、向下、向左或向右滚过空地，但直到撞上墙之前它都不会停止滚动。当球停止时，它才可以选择下一个滚动方向。
#
# 给定 m × n 的迷宫(maze)，球的起始位置 (start = [start_row, start_col]) 和目的地 (destination = [destination_row, destination_col])，返回球在目的地 (destination) 停止的最短距离。如果球不能在目的地 (destination) 停止，返回 -1。
#
# 距离是指球从起始位置 ( 不包括 ) 到终点 ( 包括 ) 所经过的空地数。
#
# 你可以假设迷宫的边界都是墙 ( 见例子 )。
#
# 示例 1:
#
# [图示见题面]
#
# 输入: maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [4,4]
# 输出: 12
# 解析: 一条最短路径 : left -> down -> left -> down -> right -> down -> right。
# 总距离为 1 + 1 + 3 + 1 + 2 + 2 + 2 = 12。
#
# 示例 2:
#
# [图示见题面]
#
# 输入: maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [3,2]
# 输出: -1
# 解析: 球不可能在目的地停下来。注意，你可以经过目的地，但不能在那里停下来。
#
# 示例 3:
#
# 输入: maze = [[0,0,0,0,0],[1,1,0,0,1],[0,0,0,0,0],[0,1,0,0,1],[0,1,0,0,0]], start = [4,3], destination = [0,1]
# 输出: -1
#
# 注意:
#
# - m == maze.length
#
# - n == maze[i].length
#
# - 1 <= m, n <= 100
#
# - maze[i][j] 是 0 或 1.
#
# - start.length == 2
#
# - destination.length == 2
#
# - 0 <= start_row, destination_row < m
#
# - 0 <= start_col, destination_col < n
#
# - 球和目的地都存在于一个空地中，它们最初不会处于相同的位置。
#
# -
#
# 迷宫至少包含两个空地。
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
