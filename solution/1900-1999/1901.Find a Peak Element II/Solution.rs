// ============================================================================
// 1901. 寻找峰值 II - 方法一：按行二分查找
//
// 【算法思路】
// 对行号范围 [l, r] 进行二分：取中间行 mid，线性扫描找出该行最大值的列下标 j。
// 由于 mat[mid][j] 已经是第 mid 行的最大值（严格大于左右邻居），只需与下方元素 mat[mid + 1][j] 比较：若 mat[mid][j] > mat[mid + 1][j]，则上半部分 [l, mid] 必存在峰值，令 r = mid；否则下半部分 [mid + 1, r] 必存在峰值，令 l = mid + 1。
// 当 l == r 时，第 l 行的最大值位置 (l, j) 必定严格大于其上下左右四个邻居，即为合法峰值。
//
// 【图示推演】
// 示例: mat = [[10, 20, 15], [21, 30, 14], [7, 16, 32]], [l=0, r=2]
// mid=1: 第 1 行最大值 mat[1][1]=30 > mat[2][1]=16 -> r=1, 区间 [0, 1]
// mid=0: 第 0 行最大值 mat[0][1]=20 < mat[1][1]=30 -> l=1, 区间 [1, 1]
// 收敛于 l=1，第 1 行最大值在 j=1 -> 返回 [1, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n log m)，其中 m 为行数、n 为列数，二分 O(log m) 次，每次找行最大值 O(n)。
// - 空间复杂度：O(1)，仅使用常量辅助变量。
// ============================================================================

impl Solution {
    pub fn find_peak_grid(mat: Vec<Vec<i32>>) -> Vec<i32> {
        let mut l: usize = 0;
        let mut r: usize = mat.len() - 1;
        while l < r {
            // 对行区间 [l, r] 取中点 mid
            let mid: usize = (l + r) >> 1;
            let j: usize = mat[mid]
                .iter()
                .position(|&x| x == *mat[mid].iter().max().unwrap())
                .unwrap();
            // 中行最大值大于正下方元素，峰值必在上半区
            if mat[mid][j] > mat[mid + 1][j] {
                r = mid;
            } else {
                // 否则向数值更大的下半区收缩
                l = mid + 1;
            }
        }
        let j: usize = mat[l]
            .iter()
            .position(|&x| x == *mat[l].iter().max().unwrap())
            .unwrap();
        vec![l as i32, j as i32]
    }
}
