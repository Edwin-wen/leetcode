# ============================================================================
# 1254. 统计封闭岛屿的数目 - 方法二：并查集
#
# 【算法思路】
# 使用大小为 m * n + 1 的并查集维护陆地连通块，额外引入编号为 m * n 的虚拟节点代表「网格边界」。
# 第一遍遍历网格：若格子 (i, j) 位于边界，将其与虚拟节点 m * n 合并；若 (i, j) 为陆地，将其与下方、右方相邻的陆地合并。
# 第二遍遍历网格：对于每个陆地格子，若其所在集合的根节点恰好是它自身（说明既未与虚拟边界节点合并，又仅对每个内部连通块计数一次），则封闭岛屿数加 1。
#
# 【图示推演】
# 边界格子 -> 全部 union 到虚拟节点 m*n
# 内部陆地连通块 -> 仅内部互相 union，根为其内部某一陆地格
# 统计满足 grid[i][j]==0 且 find(i*n+j)==i*n+j 的格子数即为封闭岛屿数
#
# 【复杂度分析】
# 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为阿克曼反函数。
# 空间复杂度：O(m * n)，用于存储并查集父节点与集合大小数组。
# ============================================================================

class UnionFind:
    def __init__(self, n: int):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int):
        pa, pb = self.find(a), self.find(b)
        if pa != pb:
            if self.size[pa] > self.size[pb]:
                self.p[pb] = pa
                self.size[pa] += self.size[pb]
            else:
                self.p[pa] = pb
                self.size[pb] += self.size[pa]


class Solution:
    def closedIsland(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        uf = UnionFind(m * n + 1)
        for i in range(m):
            for j in range(n):
                if i == 0 or i == m - 1 or j == 0 or j == n - 1:
                    # 将边界格子连接到虚拟节点 m * n
                    uf.union(i * n + j, m * n)
                if grid[i][j] == 0:
                    if i < m - 1 and grid[i + 1][j] == 0:
                        # 合并当前陆地与下方、右方相邻陆地
                        uf.union(i * n + j, (i + 1) * n + j)
                    if j < n - 1 and grid[i][j + 1] == 0:
                        uf.union(i * n + j, i * n + j + 1)
        ans = 0
        for i in range(m):
            for j in range(n):
                # 统计根为自身的陆地数量，每个封闭岛屿恰好计数一次
                ans += grid[i][j] == 0 and uf.find(i * n + j) == i * n + j
        return ans
