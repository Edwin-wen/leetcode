// ============================================================================
// 84. 柱状图中最大的矩形：单调栈
//
// 【算法思路】
// 枚举每根柱子 heights[i] 作为矩形的最低高度，矩形能向左右扩展的最大宽度由两侧「第一个严格矮于 heights[i]」的下标 left[i] 和 right[i] 决定，面积为 heights[i] * (right[i] - left[i] - 1)。
// 维护一个栈内高度单调递增的下标栈：遍历到柱子 i 时，不断弹出栈顶高度 >= heights[i] 的柱子，这些被弹出柱子的右侧首个更矮边界即为 i；弹出结束后，新的栈顶即为 i 左侧首个更矮边界。
//
// 【图示推演】
// 示例：heights = [2, 1, 5, 6, 2, 3]
// i=0(h=2): 栈空 -> left[0]=-1, 入栈 [0]
// i=1(h=1): 弹出 0 -> right[0]=1; 栈空 -> left[1]=-1, 入栈 [1]
// i=2(h=5): 5>1 -> left[2]=1, 入栈 [1,2]
// i=3(h=6): 6>5 -> left[3]=2, 入栈 [1,2,3]
// i=4(h=2): 弹出 3(right[3]=4), 弹出 2(right[2]=4); 栈顶1 -> left[4]=1, 入栈 [1,4]
// i=5(h=3): 3>2 -> left[5]=4, 入栈 [1,4,5]，未弹出元素 right 默认为 n=6
// 最大面积出现在 i=2(h=5, left=1, right=4): 5 * (4 - 1 - 1) = 10
//
// 【复杂度分析】
// 时间复杂度：O(n)，每根柱子最多入栈和出栈各一次；空间复杂度：O(n)。
// ============================================================================

func largestRectangleArea(heights []int) int {
	res, n := 0, len(heights)
	var stk []int
	left, right := make([]int, n), make([]int, n)
	// right 初始化为 n，表示右侧若无更矮柱则可延伸至末尾
	for i := range right {
		right[i] = n
	}
	for i, h := range heights {
		// 栈顶柱子不矮于当前高度 h，说明 i 是栈顶右侧首个更矮位置
		for len(stk) > 0 && heights[stk[len(stk)-1]] >= h {
			right[stk[len(stk)-1]] = i
			stk = stk[:len(stk)-1]
		}
		// 弹栈后栈顶（若存在）即为当前柱子左侧最近的更矮柱子
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		} else {
			left[i] = -1
		}
		stk = append(stk, i)
	}
	for i, h := range heights {
		// 枚举每根柱子作为矩形高度，求最大矩形面积
		res = max(res, h*(right[i]-left[i]-1))
	}
	return res
}