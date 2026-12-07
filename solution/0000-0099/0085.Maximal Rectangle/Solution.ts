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

function maximalRectangle(matrix: string[][]): number {
    const n = matrix[0].length;
    const heights: number[] = new Array(n).fill(0);
    let ans = 0;

    for (const row of matrix) {
        // 按行累加各列连续「1」的高度，遇到「0」则重新计数
        for (let j = 0; j < n; ++j) {
            if (row[j] === '1') {
                heights[j] += 1;
            } else {
                heights[j] = 0;
            }
        }
        // 基于当前高度直方图求最大矩形面积并更新 ans
        ans = Math.max(ans, largestRectangleArea(heights));
    }

    return ans;
}

function largestRectangleArea(heights: number[]): number {
    let res = 0;
    const n = heights.length;
    const stk: number[] = [];
    const left: number[] = new Array(n);
    const right: number[] = new Array(n).fill(n);

    for (let i = 0; i < n; ++i) {
        // 当前高度破坏栈的单调递增性时，记录栈顶柱子的右边界
        while (stk.length && heights[stk[stk.length - 1]] >= heights[i]) {
            right[stk.pop()!] = i;
        }
        // 栈顶元素即为当前柱子左侧最近的更矮柱下标
        left[i] = stk.length === 0 ? -1 : stk[stk.length - 1];
        stk.push(i);
    }

    for (let i = 0; i < n; ++i) {
        res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
    }

    return res;
}
