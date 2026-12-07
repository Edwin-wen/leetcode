# ============================================================================
# 1102. 得分最高的路径 - 方法二：排序 + 按大小合并的并查集
#
# 【题目描述】
# 给定一个 m x n 的整数矩阵 grid，返回从 (0,0) 开始到 (m - 1, n - 1) 在四个基本方向上移动的路径的最大 分数 。
#
# 一条路径的 分数 是该路径上的最小值。
#
# - 例如，路径 8 → 4 → 5 → 9 的得分为 4 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：grid = [[5,4,5],[1,2,6],[7,4,6]]
# 输出：4
# 解释：得分最高的路径用黄色突出显示。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：grid = [[2,2,1,2,2,2],[1,2,2,2,1,2]]
# 输出：2
#
# 示例 3：
#
# [图示见题面]
#
# 输入：grid = [[3,4,6,3,4],[0,2,1,1,7],[8,8,3,2,7],[3,2,4,9,8],[4,1,2,0,0],[4,6,5,4,3]]
# 输出：3
#
# 提示：
#
# - m == grid.length
#
# - n == grid[i].length
#
# - 1 <= m, n <= 100
#
# - 0 <= grid[i][j] <= 10^9
#
# 【算法思路】
# 与方法一思路一致，将所有单元格按数值降序依次加入并查集，并与四方向上已加入的单元格合并，直到起点与终点属于同一集合。
# 本方法采用封装好的 UnionFind 类（带路径压缩与按大小合并），优化了合并过程中的树高，结构更清晰。
#
# 【图示推演】
# grid = [[5, 4, 5], [1, 2, 6], [7, 4, 6]], UnionFind(3*3)
#   激活 7, 6, 6, 5, 5 -> 起点 0 与终点 8 尚未连通
#   激活 4(0,1) -> uf.union 连通 0-(0,1)-(0,2)-(1,2)-8
#   检测到 uf.find(0) == uf.find(8)，停止循环返回 ans = 4。
#
# 【复杂度分析】
# 时间复杂度 O(mn * log(mn))，空间复杂度 O(mn)，其中 m、n 分别为矩阵行数和列数。
#
# 【语言实现说明】
# 将三元组升序排列后从尾部 pop() 降序激活，并用集合 vis 判定四邻域是否已加入并查集。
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

    # 按集合大小启发式合并两个节点所在集合
    def union(self, a: int, b: int) -> bool:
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
    def maximumMinimumPath(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        uf = UnionFind(m * n)
        q = [(v, i, j) for i, row in enumerate(grid) for j, v in enumerate(row)]
        # 升序排序以配合 pop() 按权值从大到小依次激活
        q.sort()
        ans = 0
        vis = set()
        dirs = (-1, 0, 1, 0, -1)
        # 持续激活并合并已访问邻居，直至起点与终点连通
        while uf.find(0) != uf.find(m * n - 1):
            v, i, j = q.pop()
            ans = v
            vis.add((i, j))
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (x, y) in vis:
                    uf.union(x * n + y, i * n + j)
        return ans
