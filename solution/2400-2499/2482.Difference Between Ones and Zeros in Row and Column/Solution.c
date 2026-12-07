// clang-format off
// ============================================================================
// 2482. 行和列中一和零的差值 - 方法一：行列计数模拟
// 【题目描述】
// 给你一个下标从 0 开始的 m x n 二进制矩阵 grid 。
//
// 我们按照如下过程，定义一个下标从 0 开始的 m x n 差值矩阵 diff ：
//
// - 令第 i 行一的数目为 onesRow_i 。
//
// - 令第 j 列一的数目为 onesCol_j_ 。
//
// - 令第 i 行零的数目为 zerosRow_i 。
//
// - 令第 j 列零的数目为 zerosCol_j 。
//
// - diff[i][j] = onesRow_i + onesCol_j - zerosRow_i - zerosCol_j
//
// 请你返回差值矩阵 diff 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[0,1,1],[1,0,1],[0,0,1]]
// 输出：[[0,0,4],[0,0,4],[-2,-2,2]]
// 解释：
// - diff[0][0] = onesRow_0 + onesCol_0 - zerosRow_0 - zerosCol_0 = 2 + 1 - 1 - 2 = 0
// - diff[0][1] = onesRow_0 + onesCol_1 - zerosRow_0 - zerosCol_1 = 2 + 1 - 1 - 2 = 0
// - diff[0][2] = onesRow_0 + onesCol_2 - zerosRow_0 - zerosCol_2 = 2 + 3 - 1 - 0 = 4
// - diff[1][0] = onesRow_1 + onesCol_0 - zerosRow_1 - zerosCol_0 = 2 + 1 - 1 - 2 = 0
// - diff[1][1] = onesRow_1 + onesCol_1 - zerosRow_1 - zerosCol_1 = 2 + 1 - 1 - 2 = 0
// - diff[1][2] = onesRow_1 + onesCol_2 - zerosRow_1 - zerosCol_2 = 2 + 3 - 1 - 0 = 4
// - diff[2][0] = onesRow_2 + onesCol_0 - zerosRow_2 - zerosCol_0 = 1 + 1 - 2 - 2 = -2
// - diff[2][1] = onesRow_2 + onesCol_1 - zerosRow_2 - zerosCol_1 = 1 + 1 - 2 - 2 = -2
// - diff[2][2] = onesRow_2 + onesCol_2 - zerosRow_2 - zerosCol_2 = 1 + 3 - 2 - 0 = 2
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[1,1,1],[1,1,1]]
// 输出：[[5,5,5],[5,5,5]]
// 解释：
// - diff[0][0] = onesRow_0 + onesCol_0 - zerosRow_0 - zerosCol_0 = 3 + 2 - 0 - 0 = 5
// - diff[0][1] = onesRow_0 + onesCol_1 - zerosRow_0 - zerosCol_1 = 3 + 2 - 0 - 0 = 5
// - diff[0][2] = onesRow_0 + onesCol_2 - zerosRow_0 - zerosCol_2 = 3 + 2 - 0 - 0 = 5
// - diff[1][0] = onesRow_1 + onesCol_0 - zerosRow_1 - zerosCol_0 = 3 + 2 - 0 - 0 = 5
// - diff[1][1] = onesRow_1 + onesCol_1 - zerosRow_1 - zerosCol_1 = 3 + 2 - 0 - 0 = 5
// - diff[1][2] = onesRow_1 + onesCol_2 - zerosRow_1 - zerosCol_2 = 3 + 2 - 0 - 0 = 5
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 10^5
//
// - 1 <= m * n <= 10^5
//
// - grid[i][j] 要么是 0 ，要么是 1 。
//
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

/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** onesMinusZeros(int** grid, int gridSize, int* gridColSize, int* returnSize, int** returnColumnSizes) {
    int* rows = malloc(sizeof(int) * gridSize);
    int* cols = malloc(sizeof(int) * gridColSize[0]);
    memset(rows, 0, sizeof(int) * gridSize);
    memset(cols, 0, sizeof(int) * gridColSize[0]);
    for (int i = 0; i < gridSize; i++) {
        for (int j = 0; j < gridColSize[0]; j++) {
            if (grid[i][j]) {
                // 统计每行与每列中 1 的数量
                rows[i]++;
                cols[j]++;
            }
        }
    }
    int** ans = malloc(sizeof(int*) * gridSize);
    for (int i = 0; i < gridSize; i++) {
        ans[i] = malloc(sizeof(int) * gridColSize[0]);
        for (int j = 0; j < gridColSize[0]; j++) {
            // 代入行列 1 与 0 的数量差值公式计算结果
            ans[i][j] = rows[i] + cols[j] - (gridSize - rows[i]) - (gridColSize[0] - cols[j]);
        }
    }
    // 设置返回矩阵的行数与每行列数指针
    *returnSize = gridSize;
    *returnColumnSizes = gridColSize;
    return ans;
}