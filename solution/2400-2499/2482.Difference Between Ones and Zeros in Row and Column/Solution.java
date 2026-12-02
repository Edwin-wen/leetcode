// clang-format off
// ============================================================================
// 2482. 行和列中一和零的差值 - 方法一：行列计数模拟
// 【算法思路】
// 先遍历一次矩阵，用数组 rows[i] 和 cols[j] 分别统计第 i 行和第 j 列中 1 的个数。
// 由于第 i 行共有 n 个元素、第 j 列共有 m 个元素，0 的个数分别为 n - rows[i] 和 m - cols[j]。
// 再次遍历每个格子 (i, j)，直接按公式 diff[i][j] = rows[i] + cols[j] - (n - rows[i]) - (m - cols[j]) 填入答案矩阵。
// 【图示推演】
// 示例: grid = [[0,1,1], [1,0,1], [0,0,1]], m=3, n=3
// 行 1 计数 rows = [2, 2, 1], 列 1 计数 cols = [1, 1, 3]
// diff[0][0] = 2 + 1 - (3-2) - (3-1) = 0
// diff[0][2] = 2 + 3 - (3-2) - (3-3) = 4
// diff[2][0] = 1 + 1 - (3-1) - (3-1) = -2
// 【复杂度分析】
// 时间复杂度：O(mn)，其中 m、n 分别为矩阵的行数和列数，两次遍历矩阵。
// 空间复杂度：O(m + n)，不计返回结果矩阵，仅需行列计数数组。
// ============================================================================
// clang-format on

class Solution {
    public int[][] onesMinusZeros(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] rows = new int[m];
        int[] cols = new int[n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int v = grid[i][j];
                // 统计每行与每列中 1 的出现次数
                rows[i] += v;
                cols[j] += v;
            }
        }
        int[][] diff = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 计算 onesRow + onesCol - zerosRow - zerosCol
                diff[i][j] = rows[i] + cols[j] - (n - rows[i]) - (m - cols[j]);
            }
        }
        // 返回结果矩阵 diff
        return diff;
    }
}