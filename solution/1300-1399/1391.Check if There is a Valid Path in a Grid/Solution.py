# ============================================================================
# 1391. 检查网格中是否存在有效路径 - 方法一：并查集
# 【算法思路】
# 将 m x n 网格中的每个单元格 (i, j) 映射为一维节点 i * n + j，使用并查集维护格子的连通性。
# 遍历每个单元格，根据街道类型 1~6 对应的两个开口方向，检查相邻格子是否存在反向开口（如向左连要求左侧为 1/4/6）；若两端开口互相衔接，则将两节点合并。最后判断起点 0 与终点 m * n - 1 是否属于同一连通分量。
# 【图示推演】
# 以 grid = [[2,4,3],[6,5,2]]（2x3 网格，编号 0~5）为例：
# (0,0)=2(上下) 与 (1,0)=6(右上) 在上下方向衔接 -> union(0, 3)
# (1,0)=6(右上) 与 (1,1)=5(左上) 在左右方向衔接 -> union(3, 4)
# (1,1)=5(左上) 与 (0,1)=4(右下) 在上下方向衔接 -> union(4, 1)
# (0,1)=4(右下) 与 (0,2)=3(左下) -> union(1, 2)；(0,2)=3 与 (1,2)=2 -> union(2, 5)
# 最终 find(0) == find(5)，返回 true
# 【复杂度分析】
# 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为反阿克曼函数；空间复杂度：O(m * n)。
# ============================================================================

class Solution:
    def hasValidPath(self, grid: list[list[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        # 初始化并查集，每个网格节点自成集合
        p = list(range(m * n))

        def find(x):
            if p[x] != x:
                # 路径压缩查找根节点
                p[x] = find(p[x])
            return p[x]

        def left(i, j):
            # 向左连通：要求左侧格子有向右开口（1/4/6）
            if j > 0 and grid[i][j - 1] in (1, 4, 6):
                p[find(i * n + j)] = find(i * n + j - 1)

        def right(i, j):
            if j < n - 1 and grid[i][j + 1] in (1, 3, 5):
                p[find(i * n + j)] = find(i * n + j + 1)

        def up(i, j):
            # 向上连通：要求上方格子有向下开口（2/3/4）
            if i > 0 and grid[i - 1][j] in (2, 3, 4):
                p[find(i * n + j)] = find((i - 1) * n + j)

        def down(i, j):
            if i < m - 1 and grid[i + 1][j] in (2, 5, 6):
                p[find(i * n + j)] = find((i + 1) * n + j)

        for i in range(m):
            for j in range(n):
                e = grid[i][j]
                if e == 1:
                    left(i, j)
                    right(i, j)
                elif e == 2:
                    up(i, j)
                    down(i, j)
                elif e == 3:
                    left(i, j)
                    down(i, j)
                elif e == 4:
                    right(i, j)
                    down(i, j)
                elif e == 5:
                    left(i, j)
                    up(i, j)
                else:
                    right(i, j)
                    up(i, j)
        # 检查左上角起点与右下角终点是否连通
        return find(0) == find(m * n - 1)
