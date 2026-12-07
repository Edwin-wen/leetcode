# ============================================================================
# 2812. 找出最安全路径 - 方法一：多源 BFS + 排序 + 并查集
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
