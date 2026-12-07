// ============================================================================
// 304. 二维区域和检索 - 矩阵不可变 - 方法一：二维前缀和与容斥原理
//
// 【题目描述】
// 给定一个二维矩阵 matrix，以下类型的多个请求：
//
// - 计算其子矩形范围内元素的总和，该子矩阵的 左上角 为 (row1, col1) ，右下角 为 (row2, col2) 。
//
// 实现 NumMatrix 类：
//
// - NumMatrix(int[][] matrix) 给定整数矩阵 matrix 进行初始化
//
// - int sumRegion(int row1, int col1, int row2, int col2) 返回 左上角 (row1, col1) 、右下角 (row2, col2) 所描述的子矩阵的元素 总和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入:
// ["NumMatrix","sumRegion","sumRegion","sumRegion"]
// [[[[3,0,1,4,2],[5,6,3,2,1],[1,2,0,1,5],[4,1,0,1,7],[1,0,3,0,5]]],[2,1,4,3],[1,1,2,2],[1,2,2,4]]
// 输出:
// [null, 8, 11, 12]
//
// 解释:
// NumMatrix numMatrix = new NumMatrix([[3,0,1,4,2],[5,6,3,2,1],[1,2,0,1,5],[4,1,0,1,7],[1,0,3,0,5]]);
// numMatrix.sumRegion(2, 1, 4, 3); // return 8 (红色矩形框的元素总和)
// numMatrix.sumRegion(1, 1, 2, 2); // return 11 (绿色矩形框的元素总和)
// numMatrix.sumRegion(1, 2, 2, 4); // return 12 (蓝色矩形框的元素总和)
//
// 提示：
//
// - m == matrix.length
//
// - n == matrix[i].length
//
// - 1 <= m, n <= 200
//
// - -10^5 <= matrix[i][j] <= 10^5
//
// - 0 <= row1 <= row2 < m
//
// - 0 <= col1 <= col2 < n
//
// - 最多调用 10^4 次 sumRegion 方法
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
//
// 【语言实现说明】
// Kotlin 版本采用惰性初始化策略：构造函数仅保存原矩阵引用，直到首次调用 sumRegion 时才通过 init() 计算二维前缀和矩阵。
// ============================================================================

class NumMatrix(matrix: Array<IntArray>) {
    private val n: Int
    private val m: Int
    private val matrix: Array<IntArray>
    private val prefix_sums_matrix: Array<IntArray>
    private var initialized: Boolean

    init {
        this.n = matrix.size
        this.m = matrix[0].size
        this.matrix = matrix
        this.prefix_sums_matrix = Array(n + 1) { IntArray(m + 1) }
        this.initialized = false
    }

    fun sumRegion(row1: Int, col1: Int, row2: Int, col2: Int): Int {
        // 首次查询前触发惰性初始化，确保前缀和矩阵已构建完成
        this.init()
        // 四点容斥计算查询矩形和
        return this.prefix_sums_matrix[row2 + 1][col2 + 1] -
            this.prefix_sums_matrix[row2 + 1][col1] -
            this.prefix_sums_matrix[row1][col2 + 1] +
            this.prefix_sums_matrix[row1][col1]
    }

    private fun init(): Boolean {
        if (!this.initialized) {
            for (i in 0..<this.n) {
                for (j in 0..<this.m) {
                    // 容斥递推填充 (n + 1) x (m + 1) 前缀和矩阵
                    this.prefix_sums_matrix[i + 1][j + 1] =
                        this.prefix_sums_matrix[i + 1][j] +
                        this.prefix_sums_matrix[i][j + 1] -
                        this.prefix_sums_matrix[i][j] +
                        this.matrix[i][j]
                }
            }
            this.initialized = true
            return true
        }
        return false
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such: var obj = NumMatrix(matrix) var
 * param_1 = obj.sumRegion(row1,col1,row2,col2)
 */
