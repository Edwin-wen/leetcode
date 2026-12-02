# ============================================================================
# 1878. 矩阵中最大的三个菱形和 - 方法一：对角线前缀和 + 枚举中心点 + 有序集合
#
# 【算法思路】
# 预处理两条对角线方向的前缀和：s1[i][j] 为左上到右下对角线前缀和，s2[i][j] 为右上到左下对角线前缀和（1-indexed）。
# 枚举每个格子 (i, j) 作为菱形中心及合法半径 k，利用 s1、s2 在 O(1) 时间内求出四条边之和并修正上下顶点的重复/遗漏计算。
# 用有序集合去重并只保留最大的 3 个菱形和，最后降序返回。
#
# 【图示推演】
# 中心 (i, j)，半径 k 的菱形四个顶点: 上(i-k,j) 下(i+k,j) 左(i,j-k) 右(i,j+k)
#       上(i-k,j)
#     c ╱       ╲ b      a = s1[i+k][j] - s1[i][j-k] (左下边)
# 左(i,j-k)   右(i,j+k)  b = s1[i][j+k] - s1[i-k][j] (右上边)
#     a ╲       ╱ d      c = s2[i][j-k] - s2[i-k][j] (左上边)
#       下(i+k,j)        d = s2[i+k][j] - s2[i][j+k] (右下边)
# 总和 = a + b + c + d - grid[下] + grid[上] (消除下顶点重复、补回上顶点)
#
# 【复杂度分析】
# 时间复杂度：O(m * n * min(m, n))，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
# ============================================================================

class Solution:
    def getBiggestThree(self, grid: list[list[int]]) -> list[int]:
        m, n = len(grid), len(grid[0])
        s1 = [[0] * (n + 2) for _ in range(m + 1)]
        s2 = [[0] * (n + 2) for _ in range(m + 1)]
        for i, row in enumerate(grid, 1):
            for j, x in enumerate(row, 1):
                # 预处理主对角线和副对角线前缀和
                s1[i][j] = s1[i - 1][j - 1] + x
                s2[i][j] = s2[i - 1][j + 1] + x
        ss = SortedSet()
        for i, row in enumerate(grid, 1):
            for j, x in enumerate(row, 1):
                # 计算中心 (i, j) 的最大合法菱形半径
                l = min(i - 1, m - i, j - 1, n - j)
                ss.add(x)
                for k in range(1, l + 1):
                    a = s1[i + k][j] - s1[i][j - k]
                    b = s1[i][j + k] - s1[i - k][j]
                    c = s2[i][j - k] - s2[i - k][j]
                    d = s2[i + k][j] - s2[i][j + k]
                    # 汇总四条边并修正上下顶点后加入有序集合
                    ss.add(
                        a + b + c + d - grid[i + k - 1][j - 1] + grid[i - k - 1][j - 1]
                    )
                # 仅保留最大的 3 个不同菱形和
                while len(ss) > 3:
                    ss.remove(ss[0])
        return list(ss)[::-1]
