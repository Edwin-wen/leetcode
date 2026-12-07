// ============================================================================
// 85. 最大矩形：单调栈
//
// 【题目描述】
// 给定一个仅包含 0 和 1 、大小为 rows x cols 的二维二进制矩阵，找出只包含 1 的最大矩形，并返回其面积。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
// 输出：6
// 解释：最大矩形如上图所示。
//
// 示例 2：
//
// 输入：matrix = [["0"]]
// 输出：0
//
// 示例 3：
//
// 输入：matrix = [["1"]]
// 输出：1
//
// 提示：
//
// - rows == matrix.length
//
// - cols == matrix[0].length
//
// - 1 <= rows, cols <= 200
//
// - matrix[i][j] 为 '0' 或 '1'
//
// 【算法思路】
// 枚举矩阵的每一行作为矩形底边：定义 heights[j] 为从当前行第 j 列向上连续出现字符「1」的个数（遇到「0」则归零，遇到「1」则累加 1）。
// 这样每一行都等价于第 84 题的一维柱状图最大矩形问题，直接调用单调栈在 O(n) 时间内求出以当前行为底的最大矩形面积，对所有行取最大值即可。
//
// 【图示推演】
// 示例：matrix 前三行如下
// 行0: [1, 0, 1, 0, 0] -> heights=[1, 0, 1, 0, 0] -> 最大矩形=1
// 行1: [1, 0, 1, 1, 1] -> heights=[2, 0, 2, 1, 1] -> 最大矩形=3
// 行2: [1, 1, 1, 1, 1] -> heights=[3, 1, 3, 2, 2] -> 最大矩形=6 (高2x宽3)
// 行3: [1, 0, 0, 1, 0] -> heights=[4, 0, 0, 3, 0] -> 最大矩形=4
// 综合所有行，最大面积为 6
//
// 【复杂度分析】
// 时间复杂度：O(mn)，共 m 行，每行更新高度并运行一次 O(n) 单调栈；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn maximal_rectangle(matrix: Vec<Vec<char>>) -> i32 {
        let n = matrix[0].len();
        let mut heights = vec![0; n];
        let mut ans = 0;

        for row in matrix {
            // 将二维矩阵逐行压缩为一维柱状图高度数组
            for j in 0..n {
                if row[j] == '1' {
                    heights[j] += 1;
                } else {
                    heights[j] = 0;
                }
            }
            // 调用单调栈求解当前直方图的最大矩形面积
            ans = ans.max(Self::largest_rectangle_area(&heights));
        }

        ans
    }

    fn largest_rectangle_area(heights: &Vec<i32>) -> i32 {
        let mut res = 0;
        let n = heights.len();
        let mut stk: Vec<usize> = Vec::new();
        let mut left = vec![0; n];
        let mut right = vec![n; n];

        for i in 0..n {
            // 维护栈中柱高单调递增，弹栈元素在此处确定右边界 i
            while let Some(&top) = stk.last() {
                if heights[top] >= heights[i] {
                    right[top] = i;
                    stk.pop();
                } else {
                    break;
                }
            }
            // 弹栈后的栈顶即为下标 i 左侧第一个严格更矮的位置
            left[i] = if stk.is_empty() {
                -1
            } else {
                stk[stk.len() - 1] as i32
            };
            stk.push(i);
        }

        for i in 0..n {
            res = res.max(heights[i] * (right[i] as i32 - left[i] - 1));
        }

        res
    }
}
