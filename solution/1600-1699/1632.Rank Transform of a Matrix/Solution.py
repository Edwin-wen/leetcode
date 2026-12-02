# ============================================================================
# 1632. 矩阵转换后的排名 - 方法一：按值分组排序 + 并查集
# 【算法思路】
# 若所有元素互不相同，按值从小到大贪心赋秩即可：每个格子的秩为所在行和列已有最大秩加 1。当存在相同元素时，同行或同列的相同元素必须拥有相同秩，且会通过行列关系产生连锁传递。
# 将矩阵元素按值分组并升序处理：对同一数值的所有位置 (i, j)，在并查集中合并行节点 i 与列节点 j + m，使连锁同值格子归入同一连通块；每个连通块共享其覆盖所有行、列的最大已有秩加 1，更新 ans、rowMax、colMax 后重置本轮用过的并查集节点。
# 【图示推演】
# 以 matrix = [[1, 2], [3, 4]] 为例：
# 值 1 在 (0,0)：rowMax[0]=0, colMax[0]=0 -> rank = 1, 更新 rowMax[0]=1, colMax[0]=1
# 值 2 在 (0,1)：max(rowMax[0]=1, colMax[1]=0) + 1 = 2；值 3 在 (1,0)：max(0, 1) + 1 = 2
# 值 4 在 (1,1)：max(rowMax[1]=2, colMax[1]=2) + 1 = 3 -> 结果 [[1,2],[2,3]]
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，按元素值排序耗时 O(mn log(mn))，每轮并查集操作与重置均摊近 O(1)。
# 空间复杂度：O(mn)，存储按值分组的坐标表、并查集与行列最大秩数组。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa != pb:
            if self.size[pa] > self.size[pb]:
                self.p[pb] = pa
                self.size[pa] += self.size[pb]
            else:
                self.p[pa] = pb
                self.size[pb] += self.size[pa]

    def reset(self, x):
        self.p[x] = x
        self.size[x] = 1


class Solution:
    def matrixRankTransform(self, matrix: list[list[int]]) -> list[list[int]]:
        m, n = len(matrix), len(matrix[0])
        d = defaultdict(list)
        for i, row in enumerate(matrix):
            for j, v in enumerate(row):
                d[v].append((i, j))
        row_max = [0] * m
        col_max = [0] * n
        ans = [[0] * n for _ in range(m)]
        uf = UnionFind(m + n)
        for v in sorted(d):
            rank = defaultdict(int)
            for i, j in d[v]:
                # 合并行 i 与列 j+m，将同值且同行/同列连锁的格子连通
                uf.union(i, j + m)
            for i, j in d[v]:
                # 求每个连通块覆盖的所有行与列的历史最大秩
                rank[uf.find(i)] = max(rank[uf.find(i)], row_max[i], col_max[j])
            for i, j in d[v]:
                # 统一赋值为 1 + 块内最大历史秩，并重置本轮并查集节点
                ans[i][j] = row_max[i] = col_max[j] = 1 + rank[uf.find(i)]
            for i, j in d[v]:
                uf.reset(i)
                uf.reset(j + m)
        return ans
