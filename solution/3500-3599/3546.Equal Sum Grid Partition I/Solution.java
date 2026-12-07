// clang-format off
// ============================================================================
// 3546. 等和矩阵分割 I - 方法一：枚举 + 前缀和
// 【算法思路】
// 先求矩阵所有元素总和 s；若 s 为奇数，无法平分为两个相等整数和，直接返回 false。
// 分别枚举水平分割线（按行累加前缀和 pre）和垂直分割线（按列累加前缀和 pre）：
// 若某行或某列累加后满足 pre * 2 == s 且不是最后一行/列（保证两部分均非空），则存在合法分割，返回 true；否则返回 false。
// 【图示推演】
// 以 grid = [[1, 4], [2, 3]] 为例：
// 1. 总和 s = 1 + 4 + 2 + 3 = 10（偶数，目标一半为 5）
// 2. 枚举水平分割：第 0 行和 pre = 1 + 4 = 5，满足 pre * 2 == 10 且 i = 0 < m - 1
// 3. 可在第 0 行与第 1 行之间横切，直接返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历矩阵求总和、行前缀和与列前缀和各至多一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        long s = 0;
        for (var row : grid) {
            for (int x : row) {
                s += x;
            }
        }
        // 总和为奇数直接返回 false
        if (s % 2 != 0) {
            return false;
        }
        int m = grid.length, n = grid[0].length;
        long pre = 0;
        for (int i = 0; i < m; ++i) {
            for (int x : grid[i]) {
                pre += x;
            }
            // 检查是否存在合法水平分割线（保证上下非空）
            if (pre * 2 == s && i < m - 1) {
                return true;
            }
        }
        pre = 0;
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < m; ++i) {
                pre += grid[i][j];
            }
            // 检查是否存在合法垂直分割线（保证左右非空）
            if (pre * 2 == s && j < n - 1) {
                return true;
            }
        }
        return false;
    }
}