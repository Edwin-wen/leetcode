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