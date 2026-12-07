# ============================================================================
# 3108. 带权图里旅途的最小代价 - 方法一：贪心 + 并查集
# 【算法思路】
# 按位与运算具有单调不增性质：参与运算的边越多，结果越小（或保持不变），且题目允许重复经过节点和边。
# 因此同一连通分量内任意两点之间的最小旅途代价，就是该连通分量内所有边权按位与的结果；若起点终点相同则代价为 0，若不在同一连通分量则无法到达返回 -1。
# 使用并查集先将所有边两端合并维护连通分量，再遍历所有边将边权按位与到所属连通分量根节点的 g[root] 上（初值 -1 即全 1），最后逐一回答查询。
# 【图示推演】
# 示例：n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]
# 1. 合并边：(0,1),(1,3),(1,2) -> 连通分量 {0,1,2,3}（设根为 0），独立点 {4}
# 2. 累加边权与值：g[0] = -1 & 7 & 7 & 1 = 1
# 3. 查询 [0,3]：find(0) == find(3) == 0 -> 返回 g[0] = 1
#    查询 [3,4]：find(3) != find(4) -> 返回 -1
# 【复杂度分析】
# 时间复杂度：O((n + m + q) * α(n))，其中 n、m、q 分别为节点数、边数和查询数，α 为反阿克曼函数。
# 空间复杂度：O(n)，用于存储并查集数组与各连通分量的按位与结果。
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
    def minimumCost(
        self, n: int, edges: list[list[int]], query: list[list[int]]
    ) -> list[int]:
        # 初始化各连通分量的边权按位与结果为 -1（二进制全 1）
        g = [-1] * n
        uf = UnionFind(n)
        for u, v, _ in edges:
            # 将无向边两端节点合并到同一连通分量
            uf.union(u, v)
        for u, _, w in edges:
            root = uf.find(u)
            # 将该边权按位与到所属连通分量根节点的最小代价中
            g[root] &= w

        def f(u: int, v: int) -> int:
            if u == v:
                return 0
            a, b = uf.find(u), uf.find(v)
            # 同连通分量返回该分量全边按位与值，否则不可达返回 -1
            return g[a] if a == b else -1

        return [f(s, t) for s, t in query]
