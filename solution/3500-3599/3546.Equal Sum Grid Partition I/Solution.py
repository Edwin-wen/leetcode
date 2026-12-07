# ============================================================================
# 3546. 等和矩阵分割 I - 方法一：枚举 + 前缀和
# 【算法思路】
# 先求矩阵所有元素总和 s；若 s 为奇数，无法平分为两个相等整数和，直接返回 false。
# 分别枚举水平分割线（按行累加前缀和 pre）和垂直分割线（按列累加前缀和 pre）：
# 若某行或某列累加后满足 pre * 2 == s 且不是最后一行/列（保证两部分均非空），则存在合法分割，返回 true；否则返回 false。
# 【图示推演】
# 以 grid = [[1, 4], [2, 3]] 为例：
# 1. 总和 s = 1 + 4 + 2 + 3 = 10（偶数，目标一半为 5）
# 2. 枚举水平分割：第 0 行和 pre = 1 + 4 = 5，满足 pre * 2 == 10 且 i = 0 < m - 1
# 3. 可在第 0 行与第 1 行之间横切，直接返回 true
# 【复杂度分析】
# 时间复杂度：O(m * n)，遍历矩阵求总和、行前缀和与列前缀和各至多一次。
# 空间复杂度：O(1)，仅使用常数额外变量。
# ============================================================================

class Solution:
    def canPartitionGrid(self, grid: list[list[int]]) -> bool:
        s = sum(sum(row) for row in grid)
        # 总和为奇数时无法等分
        if s % 2:
            return False
        pre = 0
        for i, row in enumerate(grid):
            pre += sum(row)
            # 枚举水平分割线，判断是否满足前 i+1 行之和为总和一半
            if pre * 2 == s and i != len(grid) - 1:
                return True
        pre = 0
        for j, col in enumerate(zip(*grid)):
            pre += sum(col)
            # 通过 zip(*grid) 按列枚举垂直分割线
            if pre * 2 == s and j != len(grid[0]) - 1:
                return True
        return False
