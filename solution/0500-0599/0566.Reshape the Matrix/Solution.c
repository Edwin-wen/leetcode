// clang-format off
// ============================================================================
// 566. 重塑矩阵 - 方法一：模拟（行优先下标映射）
//
// 【算法思路】
// 先检查原矩阵元素总数 m * n 是否等于目标矩阵大小 r * c，若不等则无法重塑，直接返回原矩阵。
// 可行时按行优先一维序号 i in [0, mn) 映射：原位置 (i / n, i % n) 搬运到目标位置 (i / c, i % c)。
//
// 【图示推演】
//   mat (2x2): [[1, 2], [3, 4]]  --展平-->  [1, 2, 3, 4]
//   i=0: mat[0][0]=1 -> ans[0][0]   i=2: mat[1][0]=3 -> ans[0][2]
//   i=1: mat[0][1]=2 -> ans[0][1]   i=3: mat[1][1]=4 -> ans[0][3]
//   重塑为 1x4: [[1, 2, 3, 4]]
//
// 【复杂度分析】
// 时间复杂度 O(rc)，空间复杂度 O(1)（不计返回结果矩阵空间）。
//
// 【语言实现说明】
// C 语言需手动 malloc 结果二维数组及 *returnColumnSizes，若无法重塑则直接透传原矩阵及列长数组。
// ============================================================================
// clang-format on

/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** matrixReshape(int** mat, int matSize, int* matColSize, int r, int c, int* returnSize, int** returnColumnSizes) {
    // 总元素个数不等时无法重塑，直接恢复原尺寸并返回 mat
    if (matSize * matColSize[0] != r * c) {
        *returnSize = matSize;
        *returnColumnSizes = matColSize;
        return mat;
    }
    *returnSize = r;
    // 为目标 r 行分配行指针数组及每行列数记录数组
    *returnColumnSizes = malloc(sizeof(int) * r);
    int** ans = malloc(sizeof(int*) * r);
    for (int i = 0; i < r; i++) {
        (*returnColumnSizes)[i] = c;
        ans[i] = malloc(sizeof(int) * c);
    }
    // 按一维展平序号将原矩阵元素逐个搬运到 r x c 矩阵
    for (int i = 0; i < r * c; i++) {
        ans[i / c][i % c] = mat[i / matColSize[0]][i % matColSize[0]];
    }
    return ans;
}