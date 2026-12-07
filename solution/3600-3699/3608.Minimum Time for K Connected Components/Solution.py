# ============================================================================
# 3608. 包含 K 个连通分量需要的最小时间 - 方法一：并查集
#
# 【算法思路】
# 正面随时间推移不断删边难以直接用并查集维护，因此将过程倒流：将所有边按移除时间升序排序，再从时间最大的边开始逆序加回图中。
# 初始时图中无边，连通分量数 cnt = n。每成功合并两个不同连通分量，cnt 减 1。
# 一旦 cnt 首次严格小于 k，说明若保留当前边（即 t 小于当前边的时间），连通分量数就不足 k，因此必须移除当前边，当前边的时间 t 即为最小时间；若全部边加完后 cnt 仍 >= k，则返回 0。
#
# 【图示推演】
# 以 n = 3, edges = [[0,1,2], [1,2,4]], k = 3 为例：
# 按时间降序加边，初始 cnt = 3
# 加入边 [1,2,4]：合并 1 与 2，cnt = 2 < 3 -> 立即返回 t = 4
# 说明在 t = 4 移除 [1,2] 及更早边后，图恰好有 3 个连通分量
#
# 【复杂度分析】
# 时间复杂度 O(m log m + m * alpha(n))，空间复杂度 O(n)，其中 n 为点数，m 为边数。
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
    def minTime(self, n: int, edges: list[list[int]], k: int) -> int:
        # 将所有边按移除时间升序排序
        edges.sort(key=lambda x: x[2])
        uf = UnionFind(n)
        cnt = n
        # 时间倒流：从最晚被移除的边开始依次合并连通分量
        for u, v, t in edges[::-1]:
            if uf.union(u, v):
                cnt -= 1
                # 连通分量数首次小于 k 时，当前边的时间即为必须移除的最小时间
                if cnt < k:
                    return t
        return 0
