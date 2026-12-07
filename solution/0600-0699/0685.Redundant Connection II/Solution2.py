# ============================================================================
# 685. 冗余连接 II - 方法二：入度统计 + 并查集（按秩合并模板）
#
# 【题目描述】
# 在本问题中，有根树指满足以下条件的 有向 图。该树只有一个根节点，所有其他节点都是该根节点的后继。该树除了根节点之外的每一个节点都有且只有一个父节点，而根节点没有父节点。
#
# 输入一个有向图，该图由一个有着 n 个节点（节点值不重复，从 1 到 n）的树及一条附加的有向边构成。附加的边包含在 1 到 n 中的两个不同顶点间，这条附加的边不属于树中已存在的边。
#
# 结果图是一个以边组成的二维数组 edges 。 每个元素是一对 [u_i, v_i]，用以表示 有向 图中连接顶点 u_i 和顶点 v_i 的边，其中 u_i 是 v_i 的一个父节点。
#
# 返回一条能删除的边，使得剩下的图是有 n 个节点的有根树。若有多个答案，返回最后出现在给定二维数组的答案。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：edges = [[1,2],[1,3],[2,3]]
# 输出：[2,3]
#
# 示例 2：
#
# [图示见题面]
#
# 输入：edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
# 输出：[4,1]
#
# 提示：
#
# - n == edges.length
#
# - 3 <= n <= 1000
#
# - edges[i].length == 2
#
# - 1 <= u_i, v_i <= n
#
# 【算法思路】
# 与方法一分类讨论完全一致，将并查集封装为带「路径压缩」与「按集合大小合并」的 UnionFind 模板。
# 先统计每个节点的入度，若存在入度为 2 的节点，收集指向它的两条边索引 dup[0]、dup[1]；优先假设删除靠后的 dup[1]，用 uf.union 校验其余边是否无环，若成环则改删 dup[0]。
# 若无入度为 2 的节点，则附加边必然指向原根节点形成有向环，顺序调用 uf.union 直到首次返回 false 即为冗余边。
#
# 【图示推演】
# 示例：edges = [[1,2], [1,3], [2,3]]
# 入度统计：ind = [0, 1, 2] -> 节点 3 入度为 2，dup = [1([1,3]), 2([2,3])]
# 跳过 dup[1]=[2,3]，检验 [1,2] 与 [1,3]：uf.union 均返回 true（无环）
# 因此保留前边、删去较后出现的 dup[1] = [2,3]
#
# 【复杂度分析】
# - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数。
# - 空间复杂度：O(n)，入度数组与并查集各占用 O(n) 空间。
# ============================================================================

class UnionFind:
    __slots__ = "p", "size"

    def __init__(self, n: int):
        self.p: list[int] = list(range(n))
        self.size: list[int] = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        # 两端点已连通时返回 False，表示出现环
        if pa == pb:
            return False
        # 按集合大小将小集合并入大集合
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def findRedundantDirectedConnection(self, edges: list[list[int]]) -> list[int]:
        n = len(edges)
        # 统计各节点入度
        ind = [0] * n
        for _, v in edges:
            ind[v - 1] += 1
        # 找出指向入度为 2 节点的两条边索引
        dup = [i for i, (_, v) in enumerate(edges) if ind[v - 1] == 2]
        uf = UnionFind(n)
        if dup:
            for i, (u, v) in enumerate(edges):
                # 先跳过 dup[1] 检查其余边；若仍成环则删 dup[0]
                if i == dup[1]:
                    continue
                if not uf.union(u - 1, v - 1):
                    return edges[dup[0]]
            return edges[dup[1]]
        for i, (u, v) in enumerate(edges):
            # 无入度 2 节点时，第一条合并失败的边即为冗余边
            if not uf.union(u - 1, v - 1):
                return edges[i]
