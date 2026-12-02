# ============================================================================
# 1627. 带阈值的图连通性 - 方法一：并查集 + 调和级数枚举倍数
# 【算法思路】
# 若两座城市存在大于 threshold 的公因数 z，则它们必然同为 z 的倍数；因此只需对每个 z ∈ (threshold, n]，将 z 与它的所有倍数 2z, 3z, ... 在并查集中合并，即可完整建立图的连通分量。
# 预处理完成后，对每个查询 [a, b]，只需在并查集中判断 find(a) == find(b) 即可在近乎 O(1) 时间内回答是否连通。
# 【图示推演】
# 以 n = 6, threshold = 2 为例：
# 枚举 z = 3：合并 (3, 6)；z = 4, 5, 6 无 <= 6 的更大倍数
# 连通块：{1}, {2}, {3, 6}, {4}, {5}
# 查询 [1,4]->false, [2,5]->false, [3,6]->true
# 【复杂度分析】
# 时间复杂度：O((n log n + q) * α(n))，枚举倍数的总次数为调和级数 O(n log n)，q 为查询数。
# 空间复杂度：O(n)，并查集父指针与秩数组占用 O(n) 空间。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            # 路径压缩查找连通块代表元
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
    def areConnected(
        self, n: int, threshold: int, queries: list[list[int]]
    ) -> list[bool]:
        uf = UnionFind(n + 1)
        for a in range(threshold + 1, n + 1):
            # 将大于 threshold 的公因数 a 与其倍数依次合并
            for b in range(a + a, n + 1, a):
                uf.union(a, b)
        # 逐个查询两点是否同根
        return [uf.find(a) == uf.find(b) for a, b in queries]
