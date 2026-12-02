# ============================================================================
# 1631. 最小体力消耗路径 - 方法一：Kruskal 思想 + 并查集
# 【算法思路】
# 将每个格子视为图的顶点，相邻两格的高度差绝对值视为无向边权，问题等价于求起点 (0, 0) 到终点 (m-1, n-1) 的最小瓶颈路径。
# 收集所有向右、向下的相邻边并按边权升序排序，依次用并查集合并边的两端点；一旦起点 0 与终点 m*n-1 首次连通，当前加入的边权即为最小体力消耗值。
# 【图示推演】
# 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
# 边权 0：(0,1)-(0,2), (0,2)-(1,2) 合并
# 边权 1：(0,0)-(0,1) 合并
# 边权 2：(0,0)-(1,0), (1,0)-(2,0), (2,0)-(2,1), (2,1)-(2,2) 合并 -> 起点与终点连通，返回 2
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，边数约为 2mn，排序耗时 O(mn log(mn))。
# 空间复杂度：O(mn)，存储边集与并查集数组。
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

    def connected(self, a, b):
        return self.find(a) == self.find(b)


class Solution:
    def minimumEffortPath(self, heights: list[list[int]]) -> int:
        m, n = len(heights), len(heights[0])
        uf = UnionFind(m * n)
        e = []
        dirs = (0, 1, 0)
        for i in range(m):
            for j in range(n):
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n:
                        # 收集向右、向下的相邻边及其高度差
                        e.append(
                            (abs(heights[i][j] - heights[x][y]), i * n + j, x * n + y)
                        )
        # 按边权从小到大排序
        e.sort()
        for h, a, b in e:
            uf.union(a, b)
            # 起点与终点首次连通时返回当前边权
            if uf.connected(0, m * n - 1):
                return h
        return 0
