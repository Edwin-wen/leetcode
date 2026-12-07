# ============================================================================
# 323. 无向图中连通分量的数目 - 方法二：并查集
#
# 【题目描述】
# 你有一个包含 n 个节点，下标从 0 到 n - 1 的图。给定一个整数 n 和一个数组 edges ，其中 edges[i] = [a_i, b_i] 表示图中 a_i 和 b_i 之间有一条边。
#
# 返回 图中已连接分量的数目 。
#
# 示例 1:
#
# [图示见题面]
#
# 输入: n = 5, edges = [[0, 1], [1, 2], [3, 4]]
# 输出: 2
#
# 示例 2:
#
# [图示见题面]
#
# 输入: n = 5, edges = [[0,1], [1,2], [2,3], [3,4]]
# 输出: 1
#
# 提示：
#
# - 1 <= n <= 2000
#
# - 1 <= edges.length <= 5000
#
# - edges[i] = [a_i, b_i]
#
# - 0 <= a_i <= b_i < n
#
# - a_i != b_i
#
# - edges 中不会出现重复的边
#
# 【算法思路】
# 初始时有 n 个互不连通的独立节点，即连通分量数目为 n。
# 使用带路径压缩和按规模合并的并查集遍历每条边 (a, b)：若 a 和 b 原先不属于同一连通块，则合并二者并将连通分量总数减 1。
#
# 【图示推演】
# 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
#   初始集合: {0}, {1}, {2}, {3}, {4}  (分量数 = 5)
#   边 [0,1]: 合并 0, 1 -> {0,1}, {2}, {3}, {4} (分量数 = 4)
#   边 [1,2]: 合并 1, 2 -> {0,1,2}, {3}, {4}    (分量数 = 3)
#   边 [3,4]: 合并 3, 4 -> {0,1,2}, {3,4}       (分量数 = 2)
#
# 【复杂度分析】
# 时间复杂度：O(n + m * α(n))，其中 α(n) 为反阿克曼函数，近似常数。
# 空间复杂度：O(n)，用于维护父节点数组 p 与集合大小数组 size。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        # 初始化并查集父数组与各连通块规模
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        # 查找根节点的同时进行路径压缩
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        # 按规模大小决定合并方向
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def countComponents(self, n: int, edges: list[list[int]]) -> int:
        uf = UnionFind(n)
        # 每条边合并成功一次，连通分量数减少 1
        for a, b in edges:
            n -= uf.union(a, b)
        return n
