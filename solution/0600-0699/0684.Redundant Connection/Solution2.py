# ============================================================================
# 684. 冗余连接 - 方法二：并查集（按秩合并模板）
#
# 【算法思路】
# 在方法一基础上将并查集封装为独立结构 UnionFind，同时使用「路径压缩」与「按集合大小合并（按秩合并）」两种优化。
# 每次调用 union(a - 1, b - 1) 时，若两节点根节点相同则返回 false，表示该边导致成环；否则将较小集合并入较大集合并返回 true。
# 按 edges 顺序逐条合并，遇到的第一条使 union 返回 false 的边即为环中最后出现的冗余边。
#
# 【图示推演】
# 示例：edges = [[1,2], [2,3], [3,4], [1,4], [1,5]]（0-based：0..4）
# 初始 p = [0,1,2,3,4], size = [1,1,1,1,1]
# 1) [1,2] -> 合并 {0,1}，size=2
# 2) [2,3] -> 合并 {0,1,2}，size=3
# 3) [3,4] -> 合并 {0,1,2,3}，size=4
# 4) [1,4] -> find(0) 与 find(3) 根相同，union 返回 false -> 返回 [1,4]
#
# 【复杂度分析】
# - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数，可视为近似 O(n)。
# - 空间复杂度：O(n)，维护父节点数组 p 与集合大小数组 size。
# ============================================================================

class UnionFind:
    __slots__ = "p", "size"

    def __init__(self, n: int):
        # 初始化父列表 p 与各集合大小 size
        self.p: list[int] = list(range(n))
        self.size: list[int] = [1] * n

    def find(self, x: int) -> int:
        # 递归路径压缩查找根节点
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        # 若已同根则合并失败，说明出现环
        if pa == pb:
            return False
        # 按集合规模将小集合合并到大集合中
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def findRedundantConnection(self, edges: list[list[int]]) -> list[int]:
        uf = UnionFind(len(edges))
        for a, b in edges:
            # 首次合并失败对应的边即为答案
            if not uf.union(a - 1, b - 1):
                return [a, b]
