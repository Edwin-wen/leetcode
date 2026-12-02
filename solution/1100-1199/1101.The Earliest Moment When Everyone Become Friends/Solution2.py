# ============================================================================
# 1101. 彼此熟识的最早时间 - 方法二：排序 + 按秩（大小）合并并查集
# 【算法思路】
# 与方法一相同，先将日志按时间戳升序排序，再依次合并结交的两人并维护剩余连通分量数 n。
# 本方法将并查集封装为独立的 UnionFind 类，同时结合路径压缩与按集合大小合并（小树挂到大树下），union 仅在真正发生合并时返回 true，进一步保证树高平衡。
# 【图示推演】
# 以 n=4, logs=[[1,0,1], [2,2,3], [3,0,2]] 为例：
#   t=1 unite(0,1) 返回 true -> n=3, size[root]=2
#   t=2 unite(2,3) 返回 true -> n=2, size[root]=2
#   t=3 unite(0,2) 返回 true -> n=1 -> 全体连通，返回 3
# 【复杂度分析】
# 时间复杂度：O(m log m + m * α(n))，m 为日志条数；空间复杂度：O(n)，存储父节点与集合大小数组。
# ============================================================================

class UnionFind:
    __slots__ = ('p', 'size')

    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            # 路径压缩查找代表元
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        # 按集合大小合并，保证树高受控
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def earliestAcq(self, logs: list[list[int]], n: int) -> int:
        uf = UnionFind(n)
        for t, x, y in sorted(logs):
            # 合并两个不同朋友圈，连通分量减为 1 时返回当前时间戳
            if uf.union(x, y):
                n -= 1
                if n == 1:
                    return t
        return -1
