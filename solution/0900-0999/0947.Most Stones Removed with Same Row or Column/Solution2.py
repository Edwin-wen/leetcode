# ============================================================================
# 947. 移除最多的同行或同列石头 - 方法二：并查集（行列映射优化）
# 【算法思路】
# 为避免两两枚举石头带来的 O(n^2) 开销，可将行号 x 与列号 y + m（m = 10001 作为偏移量区分行列）直接作为并查集节点。
# 遍历每块石头 (x, y)，将行节点 x 与列节点 y + m 合并；同一行或同一列的石头会自动连通到同一集合。最后统计所有石头行节点的不同根节点个数（即连通分量数），用石头总数减去该值即为答案。
# 【图示推演】
# 例：stones = [[0,0], [0,1], [1,0]]，偏移量 m = 10001
# (0,0)：合并 行0 与 列10001
# (0,1)：合并 行0 与 列10002 -> {行0, 列10001, 列10002}
# (1,0)：合并 行1 与 列10001 -> 全部连通为 1 个集合，答案 = 3 - 1 = 2。
# 【复杂度分析】
# 时间复杂度：O(n * alpha(m))，其中 m = 10001。空间复杂度：O(m)。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            # 路径压缩查找根节点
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
    def removeStones(self, stones: list[list[int]]) -> int:
        m = 10001
        uf = UnionFind(m << 1)
        for x, y in stones:
            # 将行坐标 x 与偏移后的列坐标 y + m 合并
            uf.union(x, y + m)
        # 总石头数减去不同根节点数量即为最大移除数
        return len(stones) - len({uf.find(x) for x, _ in stones})
