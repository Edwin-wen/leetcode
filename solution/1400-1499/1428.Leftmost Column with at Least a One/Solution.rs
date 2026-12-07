// ============================================================================
// 1428. 至少有一个 1 的最左端列 - 方法一：二分查找
// 【题目描述】
// 行排序二进制矩阵 表示所有元素都是 0 或 1，并且矩阵的每一行都以非递减排序。
//
// 给定一个 行排序二进制矩阵 binaryMatrix，返回至少包含一个 1 的 最左端列 的索引（从 0 开始）。如果这样的列不存在，返回 -1。
//
// 您不能直接访问该二进制矩阵。你只可以通过 BinaryMatrix 接口来访问。
//
// - BinaryMatrix.get(row, col) 返回位于索引 (row, col) （从 0 开始）的元素。
//
// - BinaryMatrix.dimensions() 返回含有 2 个元素的列表 [rows, cols]，表示这是一个 rows * cols的矩阵。
//
// 如果提交的答案调用 BinaryMatrix.get 超过 1000 次，则该答案会被判定为错误答案。提交任何试图规避判定机制的答案将会被取消资格。
//
// 下列示例中， mat 为给定的二进制矩阵。您不能直接访问该矩阵。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: mat = [[0,0],[1,1]]
// 输出: 0
//
// 示例 2:
//
// [图示见题面]
//
// 输入: mat = [[0,0],[0,1]]
// 输出: 1
//
// 示例 3:
//
// [图示见题面]
//
// 输入: mat = [[0,0],[0,0]]
// 输出: -1
//
// 提示:
//
// - rows == mat.length
//
// - cols == mat[i].length
//
// - 1 <= rows, cols <= 100
//
// - mat[i][j] 只会是 0 或 1。
//
// - mat[i] 已按非递减顺序排序。
//
// 【算法思路】
// 矩阵每一行都只包含 0 和 1 且呈非递减排列（所有 0 在左，所有 1 在右），同时题目限制 get 调用次数不超过 1000 次（m, n <= 100，m * log2(n) <= 700）。
// 先通过 dimensions() 获取行数 m 和列数 n，初始化最左列答案 ans = n。
// 对每一行在 [0, n) 范围内进行左边界二分查找，定位该行第一个 1 所在的列下标 l，并用 ans = min(ans, l) 更新全局最左列；若最终 ans >= n 说明全矩阵无 1，返回 -1。
// 【图示推演】
// mat = [[0, 0, 1], [0, 1, 1]], m=2, n=3, 初始 ans=3
// 第 0 行 [0,0,1]: 二分得第一个 1 在列 l=2 -> ans = min(3, 2) = 2
// 第 1 行 [0,1,1]: 二分得第一个 1 在列 l=1 -> ans = min(2, 1) = 1
// ans=1 < 3 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(m log n)，对 m 行各执行一次 O(log n) 二分查找。
// 空间复杂度：O(1)，仅使用常数个辅助变量。
// ============================================================================

/**
 * // This is the BinaryMatrix's API interface.
 * // You should not implement it, or speculate about its implementation
 *  struct BinaryMatrix;
 *  impl BinaryMatrix {
 *     fn get(row: i32, col: i32) -> i32;
 *     fn dimensions() -> Vec<i32>;
 * };
 */

impl Solution {
    pub fn left_most_column_with_one(binaryMatrix: &BinaryMatrix) -> i32 {
        let e = binaryMatrix.dimensions();
        let m = e[0] as usize;
        let n = e[1] as usize;
        let mut ans = n;

        for i in 0..m {
            let (mut l, mut r) = (0, n);
            while l < r {
                // 对第 i 行执行左边界二分查找首个 1
                let mid = (l + r) / 2;
                if binaryMatrix.get(i as i32, mid as i32) == 1 {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            // 更新全局最左 1 的列索引
            ans = ans.min(l);
        }

        // 若未找到 1 则返回 -1
        if ans >= n {
            -1
        } else {
            ans as i32
        }
    }
}
