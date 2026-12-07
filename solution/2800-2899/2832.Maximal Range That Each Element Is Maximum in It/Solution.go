// ============================================================================
// 2832. 每个元素为最大值的最大范围 - 方法一：单调栈
//
// 【算法思路】
// 元素 nums[i] 作为子数组最大值的最长范围，取决于其左右两侧第一个严格大于它的元素位置。
// 用单调递减栈从左到右扫描，求出每个元素左侧第一个更大元素的下标 left[i]（不存在则为 -1）；
// 再从右到左扫描，求出右侧第一个更大元素的下标 right[i]（不存在则为 n）。
// 最终 nums[i] 对应的最大范围长度为 right[i] - left[i] - 1。
//
// 【图示推演】
// 以 nums = [1, 5, 4, 3, 6] 为例：
//   left  = [-1, -1, 1, 2, -1]（左侧首个更大元素下标）
//   right = [ 1,  4, 4, 4,  5]（右侧首个更大元素下标）
//   ans[i] = right[i] - left[i] - 1 => [1, 4, 2, 1, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各两次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================

func maximumLengthOfRanges(nums []int) []int {
	n := len(nums)
	left := make([]int, n)
	right := make([]int, n)
	for i := range left {
		left[i] = -1
		right[i] = n
	}
	stk := []int{}
	for i, x := range nums {
		// 维护单调递减栈，弹出不大于 x 的元素
		for len(stk) > 0 && nums[stk[len(stk)-1]] <= x {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			// 栈顶即为左侧第一个严格大于 x 的下标
			left[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	stk = []int{}
	for i := n - 1; i >= 0; i-- {
		x := nums[i]
		// 反向扫描求右侧第一个严格大于 x 的下标
		for len(stk) > 0 && nums[stk[len(stk)-1]] <= x {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			right[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	ans := make([]int, n)
	for i := range ans {
		// 计算开区间 (left[i], right[i]) 的长度
		ans[i] = right[i] - left[i] - 1
	}
	return ans
}