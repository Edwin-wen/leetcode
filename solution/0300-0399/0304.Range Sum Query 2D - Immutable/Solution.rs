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
// Rust 版本采用惰性初始化策略：在首次调用 sum_region(&mut self, ...) 时调用 initialize_prefix_vec 构建前缀和矩阵。
// ============================================================================

/**
 * Your NumMatrix object will be instantiated and called as such:
 * let obj = NumMatrix::new(matrix);
 * let ret_1: i32 = obj.sum_region(row1, col1, row2, col2);
 */

struct NumMatrix {
    // Of size (N + 1) * (M + 1)
    prefix_vec: Vec<Vec<i32>>,
    n: usize,
    m: usize,
    is_initialized: bool,
    ref_vec: Vec<Vec<i32>>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl NumMatrix {
    fn new(matrix: Vec<Vec<i32>>) -> Self {
        NumMatrix {
            prefix_vec: vec![vec![0; matrix[0].len() + 1]; matrix.len() + 1],
            n: matrix.len(),
            m: matrix[0].len(),
            is_initialized: false,
            ref_vec: matrix,
        }
    }

    fn sum_region(&mut self, row1: i32, col1: i32, row2: i32, col2: i32) -> i32 {
        // 若尚未初始化前缀和矩阵，则在首次查询时延迟构建
        if !self.is_initialized {
            self.initialize_prefix_vec();
        }
        // Since i32 will let `rustc` complain, just make it happy
        let row1: usize = row1 as usize;
        let col1: usize = col1 as usize;
        let row2: usize = row2 as usize;
        let col2: usize = col2 as usize;
        // Return the value in O(1)
        // O(1) 四点容斥求子矩阵总和
        self.prefix_vec[row2 + 1][col2 + 1]
            - self.prefix_vec[row2 + 1][col1]
            - self.prefix_vec[row1][col2 + 1]
            + self.prefix_vec[row1][col1]
    }

    fn initialize_prefix_vec(&mut self) {
        // Initialize the prefix sum vector
        for i in 0..self.n {
            for j in 0..self.m {
                // 二维前缀和递推：上 + 左 - 左上 + 当前值
                self.prefix_vec[i + 1][j + 1] =
                    self.prefix_vec[i][j + 1] + self.prefix_vec[i + 1][j] - self.prefix_vec[i][j]
                        + self.ref_vec[i][j];
            }
        }
        self.is_initialized = true;
    }
}
