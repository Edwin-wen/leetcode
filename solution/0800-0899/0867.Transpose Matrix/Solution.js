// ============================================================================
// 867. 转置矩阵 - 方法一：模拟
//
// 【算法思路】
// 矩阵转置的本质是交换行索引与列索引：若原矩阵 matrix 的尺寸为 m 行 n 列，则转置后的结果矩阵 ans 尺寸为 n 行 m 列。
// 遍历结果矩阵的每个位置 (i, j)（其中 0 <= i < n, 0 <= j < m），直接令 ans[i][j] = matrix[j][i] 即可完成转置。
//
// 【图示推演】
// 示例：matrix = [[1, 2, 3], [4, 5, 6]] (m=2, n=3)
// 原矩阵 (2x3)      转置矩阵 ans (3x2)
//   1  2  3           1  4   (i=0: matrix[0][0], matrix[1][0])
//   4  5  6   ===>    2  5   (i=1: matrix[0][1], matrix[1][1])
//                     3  6   (i=2: matrix[0][2], matrix[1][2])
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，需要遍历矩阵中的所有元素各一次。
// - 空间复杂度：O(1)（不计返回结果矩阵 ans 所占用的 O(m * n) 空间）。
// ============================================================================

/**
 * @param {number[][]} matrix
 * @return {number[][]}
 */
var transpose = function (matrix) {
    const [m, n] = [matrix.length, matrix[0].length];
    // 初始化 n 行 m 列的结果矩阵
    const ans = Array.from({ length: n }, () => Array(m).fill(0));
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < m; ++j) {
            // 将原矩阵 (j, i) 位置的值映射到转置矩阵 (i, j)
            ans[i][j] = matrix[j][i];
        }
    }
    return ans;
};
