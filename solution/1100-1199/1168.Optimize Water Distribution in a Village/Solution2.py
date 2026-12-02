# ============================================================================
# 1168. 水资源分配优化 - 方法二：Kruskal 算法（按秩合并并查集）
# 【算法思路】
# 与方法一相同，引入虚拟水源节点 0 并将其到各房子的建井边加入边集，按边权升序排序后执行 Kruskal 最小生成树算法。
# 本方法将并查集封装为支持路径压缩与按大小合并的 UnionFind 类，由 union 返回是否发生有效合并，使主循环逻辑更清晰。
# 【图示推演】
# 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
#   边集排序后依次尝试 uf.union(a, b)：
#   (0,1,1) -> true, ans=1; (1,2,1) -> true, ans=2; (2,3,1) -> true, ans=3
#   成功合并 n=3 条边后全部连通，返回 3。
# 【复杂度分析】
# 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
# ============================================================================

class UnionFind:
    __slots__ = ("p", "size")

    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        # 按连通分量大小合并
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def minCostToSupplyWater(
        self, n: int, wells: list[int], pipes: list[list[int]]
    ) -> int:
        for i, w in enumerate(wells, 1):
            # 添加虚拟水源 0 到各房子的建井边
            pipes.append([0, i, w])
        pipes.sort(key=lambda x: x[2])
        uf = UnionFind(n + 1)
        ans = 0
        for a, b, c in pipes:
            # 若两节点不连通则合并并累加费用，满 n 条边返回
            if uf.union(a, b):
                ans += c
                n -= 1
                if n == 0:
                    return ans
