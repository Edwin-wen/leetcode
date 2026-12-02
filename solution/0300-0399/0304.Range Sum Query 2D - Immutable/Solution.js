// ============================================================================
// 304. 二维区域和检索 - 矩阵不可变 - 方法一：二维前缀和与容斥原理
//
// 【算法思路】
// 定义二维前缀和数组 s[i + 1][j + 1] 表示原矩阵从左上角 (0, 0) 到右下角 (i, j) 所围成子矩形的元素总和（第 0 行与第 0 列补 0 作为哨兵）。
// 根据二维容斥原理，构造递推式为：
//   s[i + 1][j + 1] = s[i + 1][j] + s[i][j + 1] - s[i][j] + matrix[i][j]
// 查询左上角 (row1, col1) 到右下角 (row2, col2) 的子矩阵和时，同样利用容斥去掉上方与左侧区域并补回重复扣除的左上角：
//   s[row2 + 1][col2 + 1] - s[row2 + 1][col1] - s[row1][col2 + 1] + s[row1][col1]
//
// 【图示推演】
// 容斥示意图（求右下阴影区域 R）：
//   +-------+-------+
//   |   A   |   B   |  整块 = s[row2+1][col2+1]
//   +-------+-------+  减去上方 (A+B) = s[row1][col2+1]
//   |   C   |   R   |  减去左侧 (A+C) = s[row2+1][col1]
//   +-------+-------+  加回多减的 A   = s[row1][col1]
//
// 【复杂度分析】
// - 时间复杂度：预处理 O(mn)，单次 sumRegion 查询 O(1)。
// - 空间复杂度：O(mn)，二维前缀和数组占用 (m + 1) x (n + 1) 空间。
// ============================================================================

/**
 * @param {number[][]} matrix
 */
var NumMatrix = function (matrix) {
    const m = matrix.length;
    const n = matrix[0].length;
    // 创建 (m + 1) x (n + 1) 二维前缀和数组
    this.s = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 容斥计算前缀矩形和 s[i + 1][j + 1]
            this.s[i + 1][j + 1] =
                this.s[i + 1][j] + this.s[i][j + 1] - this.s[i][j] + matrix[i][j];
        }
    }
};

/**
 * @param {number} row1
 * @param {number} col1
 * @param {number} row2
 * @param {number} col2
 * @return {number}
 */
NumMatrix.prototype.sumRegion = function (row1, col1, row2, col2) {
    // 大前缀减去上、左前缀并加回左上交集
    return (
        this.s[row2 + 1][col2 + 1] -
        this.s[row2 + 1][col1] -
        this.s[row1][col2 + 1] +
        this.s[row1][col1]
    );
};

/**
 * Your NumMatrix object will be instantiated and called as such:
 * var obj = new NumMatrix(matrix)
 * var param_1 = obj.sumRegion(row1,col1,row2,col2)
 */
