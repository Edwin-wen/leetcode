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

func maximalRectangle(matrix [][]byte) int {
	n := len(matrix[0])
	heights := make([]int, n)
	ans := 0
	for _, row := range matrix {
		// 逐行更新各列向上连续「1」的高度，遇「0」重置为 0
		for j, v := range row {
			if v == '1' {
				heights[j]++
			} else {
				heights[j] = 0
			}
		}
		// 将问题规约为一维直方图最大矩形问题并更新全局最优解
		ans = max(ans, largestRectangleArea(heights))
	}
	return ans
}

func largestRectangleArea(heights []int) int {
	res, n := 0, len(heights)
	var stk []int
	left, right := make([]int, n), make([]int, n)
	for i := range right {
		right[i] = n
	}
	for i, h := range heights {
		// 维护单调递增栈，弹出不矮于当前高度 h 的栈顶并记录其右边界
		for len(stk) > 0 && heights[stk[len(stk)-1]] >= h {
			right[stk[len(stk)-1]] = i
			stk = stk[:len(stk)-1]
		}
		// 记录当前柱子左侧首个严格更矮柱的下标
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		} else {
			left[i] = -1
		}
		stk = append(stk, i)
	}
	for i, h := range heights {
		res = max(res, h*(right[i]-left[i]-1))
	}
	return res
}