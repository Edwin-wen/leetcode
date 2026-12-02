// ============================================================================
// 73. 矩阵置零 - 方法一：数组标记
//
// 【算法思路】
// 若在扫描过程中就地清零，会把尚未检查的原有 0 与新置的 0 混为一谈，导致整片矩阵被误清。
// 因此采用两遍扫描：第一遍仅用布尔数组 row[m] 与 col[n] 记录哪些行、列原本包含 0；
// 第二遍遍历所有元素，只要所属行或所属列被打上标记（row[i] || col[j]），就将该格置零。
//
// 【图示推演】
// 以 matrix = [[1,1,1],[1,0,1],[1,1,1]] 为例：
// 第 1 遍扫描：发现 (1,1) 为 0 -> 标记 row = [F, T, F], col = [F, T, F]
// 第 2 遍置零：凡满足 row[i] 或 col[j] 为 T 的位置均设为 0
// 结果矩阵：[[1,0,1],[0,0,0],[1,0,1]]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，遍历矩阵两次；空间复杂度：O(m + n)，用于存储行和列布尔标记数组。
// ============================================================================

/**
 * @param {number[][]} matrix
 * @return {void} Do not return anything, modify matrix in-place instead.
 */
var setZeroes = function (matrix) {
    const m = matrix.length;
    const n = matrix[0].length;
    // 用 row 和 col 记录待清零的行与列
    const row = Array(m).fill(false);
    const col = Array(n).fill(false);
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 第一遍扫描仅打标记，不修改原矩阵
            if (matrix[i][j] === 0) {
                row[i] = col[j] = true;
            }
        }
    }
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 第二遍根据行列标记完成置零
            if (row[i] || col[j]) {
                matrix[i][j] = 0;
            }
        }
    }
};
