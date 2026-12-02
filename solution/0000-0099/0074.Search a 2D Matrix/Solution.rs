// ============================================================================
// 74. 搜索二维矩阵 - 方法一：二分查找
//
// 【算法思路】
// 矩阵每行递增，且上一行末尾严格小于下一行开头，因此按行首尾相接后整体是一个长度为 m * n 的有序一维序列。
// 无需真正分配一维数组，只需在下标区间 [0, m * n - 1] 上二分查找：
// 每次将逻辑一维下标 mid 通过 x = mid / n、y = mid % n 映射为矩阵坐标，再与 target 比较并收缩搜索范围。
//
// 【图示推演】
// 以 matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3 (m=3, n=4) 为例：
// 一维视图下标 0..11：[1, 3, 5, 7 | 10, 11, 16, 20 | 23, 30, 34, 60]
// 第 1 轮：left=0, right=11 -> mid=5 -> (1, 1)=11 >= 3 -> right=5
// 第 2 轮：left=0, right=5  -> mid=2 -> (0, 2)=5  >= 3 -> right=2
// 第 3 轮：left=0, right=2  -> mid=1 -> (0, 1)=3  >= 3 -> right=1
// 第 4 轮：left=0, right=1  -> mid=0 -> (0, 0)=1  <  3 -> left=1 退出，matrix[0][1] == 3 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(log(mn))，标准二分查找；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn search_matrix(matrix: Vec<Vec<i32>>, target: i32) -> bool {
        let m = matrix.len();
        let n = matrix[0].len();
        let mut left = 0;
        let mut right = m * n - 1;
        // 将二维矩阵视作长度为 m*n 的有序数组进行二分
        while left < right {
            // 通过商和余数计算二维坐标
            let mid = (left + right) >> 1;
            let x = mid / n;
            let y = mid % n;
            // 锁定首个 >= target 的位置，退出后验证值是否相等
            if matrix[x][y] >= target {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        matrix[left / n][left % n] == target
    }
}
