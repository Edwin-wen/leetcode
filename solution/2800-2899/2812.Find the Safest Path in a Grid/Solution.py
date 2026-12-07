# ============================================================================
# 2812. 找出最安全路径 - 方法一：多源 BFS + 排序 + 并查集
#
# 【题目描述】
# 给你一个下标从 0 开始、大小为 n x n 的二维矩阵 grid ，其中 (r, c) 表示：
#
# - 如果 grid[r][c] = 1 ，则表示一个存在小偷的单元格
#
# - 如果 grid[r][c] = 0 ，则表示一个空单元格
#
# 你最开始位于单元格 (0, 0) 。在一步移动中，你可以移动到矩阵中的任一相邻单元格，包括存在小偷的单元格。
#
# 矩阵中路径的 安全系数 定义为：从路径中任一单元格到矩阵中任一小偷所在单元格的 最小 曼哈顿距离。
#
# 返回所有通向单元格 (n - 1, n - 1) 的路径中的 最大安全系数 。
#
# 单元格 (r, c) 的某个 相邻 单元格，是指在矩阵中存在的 (r, c + 1)、(r, c - 1)、(r + 1, c) 和 (r - 1, c) 之一。
#
# 两个单元格 (a, b) 和 (x, y) 之间的 曼哈顿距离 等于 | a - x | + | b - y | ，其中 |val| 表示 val 的绝对值。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：grid = [[1,0,0],[0,0,0],[0,0,1]]
# 输出：0
# 解释：从 (0, 0) 到 (n - 1, n - 1) 的每条路径都经过存在小偷的单元格 (0, 0) 和 (n - 1, n - 1) 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：grid = [[0,0,1],[0,0,0],[0,0,0]]
# 输出：2
# 解释：
# 上图所示路径的安全系数为 2：
# - 该路径上距离小偷所在单元格（0，2）最近的单元格是（0，0）。它们之间的曼哈顿距离为 | 0 - 0 | + | 0 - 2 | = 2 。
# 可以证明，不存在安全系数更高的其他路径。
#
# 示例 3：
#
# [图示见题面]
#
# 输入：grid = [[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]
# 输出：2
# 解释：
# 上图所示路径的安全系数为 2：
# - 该路径上距离小偷所在单元格（0，3）最近的单元格是（1，2）。它们之间的曼哈顿距离为 | 0 - 1 | + | 3 - 2 | = 2 。
# - 该路径上距离小偷所在单元格（3，0）最近的单元格是（3，2）。它们之间的曼哈顿距离为 | 3 - 3 | + | 0 - 2 | = 2 。
# 可以证明，不存在安全系数更高的其他路径。
#
# 提示：
#
# - 1 <= grid.length == n <= 400
#
# - grid[i].length == n
#
# - grid[i][j] 为 0 或 1
#
# - grid 至少存在一个小偷
#
# 【算法思路】
# 若起点 (0, 0) 或终点 (n - 1, n - 1) 存在小偷，安全系数直接为 0。
# 将所有小偷所在单元格作为起点执行多源 BFS，计算出每个单元格 (i, j) 到最近小偷的曼哈顿距离 dist[i][j]。
# 将所有单元格按 dist 从大到小排序，依次遍历并把当前格与四周 dist >= d 的相邻格在并查集中合并；首次使起点与终点连通时的 d 即为最大安全系数。
#
# 【图示推演】
# grid = [[0,0,1],[0,0,0],[0,0,0]]
# 多源 BFS 得到 dist 矩阵:
#   [2, 1, 0]
#   [3, 2, 1]
#   [4, 3, 2]
# 按 dist 降序合并: 4 -> 3 -> 2 时，路径 (0,0)-(1,0)-(2,0)-(2,1)-(2,2) 连通
# 起点与终点首次连通时 d = 2，返回 2
#
# 【复杂度分析】
# 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)，其中 n 为网格边长。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def maximumSafenessFactor(self, grid: list[list[int]]) -> int:
        n = len(grid)
        if grid[0][0] or grid[n - 1][n - 1]:
            return 0
        q = deque()
        dist = [[inf] * n for _ in range(n)]
        for i in range(n):
            for j in range(n):
                if grid[i][j]:
                    # 将所有小偷位置作为多源 BFS 起点入队
                    q.append((i, j))
                    dist[i][j] = 0
        dirs = (-1, 0, 1, 0, -1)
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < n and 0 <= y < n and dist[x][y] == inf:
                    # 松弛并记录相邻格子到最近小偷的曼哈顿距离
                    dist[x][y] = dist[i][j] + 1
                    q.append((x, y))

        q = ((dist[i][j], i, j) for i in range(n) for j in range(n))
        q = sorted(q, reverse=True)
        uf = UnionFind(n * n)
        for d, i, j in q:
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                # 按距离降序激活格子，与安全距离不小于 d 的邻居合并
                if 0 <= x < n and 0 <= y < n and dist[x][y] >= d:
                    uf.union(i * n + j, x * n + y)
            # 起点与终点首次连通时，当前 d 即为最大安全系数
            if uf.find(0) == uf.find(n * n - 1):
                return int(d)
        return 0
