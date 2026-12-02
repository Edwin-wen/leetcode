# ============================================================================
# 1489. 找到最小生成树里的关键边和伪关键边 - 方法一：Kruskal 算法
#
# 【算法思路】
# 1. 给每条边附带原始下标后按边权升序排序，先用 Kruskal 算法配合并查集求出原图的最小生成树（MST）总权值 v。
# 2. 依次枚举每条边 e = (f, t, w, i) 进行两次 Kruskal 判定：
#    - 判定关键边：跳过边 i 求 MST。若最终连通分量数 > 1（图不连通）或最小生成树权值 k > v，说明缺少边 i 无法得到权值为 v 的 MST，边 i 为关键边。
#    - 判定伪关键边：若边 i 不是关键边，强制先将边 i 加入并查集（初始权值 k = w），再对其余边执行 Kruskal。若最终总权值 k == v，说明边 i 可以出现在某棵 MST 中，为伪关键边。
#
# 【图示推演】
# 原图 MST 权值 v，枚举每条边 i：
#   1) 删边 i 跑 Kruskal -> 不连通 或 权值 > v ?  是 -> 加入关键边 ans[0]
#   2) 否则强选边 i 跑 Kruskal -> 权值 == v ?    是 -> 加入伪关键边 ans[1]
#   3) 否则（强选后权值 > v）                     -> 非 MST 边，忽略
#
# 【复杂度分析】
# - 时间复杂度：O(m^2 * alpha(n))，m 为边数，n 为顶点数，每条边至多做两次 Kruskal。
# - 空间复杂度：O(n + m)，用于并查集及边数组。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.n = n

    def union(self, a, b):
        if self.find(a) == self.find(b):
            return False
        self.p[self.find(a)] = self.find(b)
        self.n -= 1
        return True

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]


class Solution:
    def findCriticalAndPseudoCriticalEdges(
        self, n: int, edges: list[list[int]]
    ) -> list[list[int]]:
        for i, e in enumerate(edges):
            e.append(i)
        # 记录原下标并按边权升序排序，先求原 MST 权值 v
        edges.sort(key=lambda x: x[2])
        uf = UnionFind(n)
        v = sum(w for f, t, w, _ in edges if uf.union(f, t))
        ans = [[], []]
        for f, t, w, i in edges:
            uf = UnionFind(n)
            k = sum(z for x, y, z, j in edges if j != i and uf.union(x, y))
            # 删去边 i 后不连通或权值超过 v，判定为关键边
            if uf.n > 1 or (uf.n == 1 and k > v):
                ans[0].append(i)
                continue

            uf = UnionFind(n)
            uf.union(f, t)
            k = w + sum(z for x, y, z, j in edges if j != i and uf.union(x, y))
            # 强制先选边 i 仍能凑出权值 v，判定为伪关键边
            if k == v:
                ans[1].append(i)
        return ans
